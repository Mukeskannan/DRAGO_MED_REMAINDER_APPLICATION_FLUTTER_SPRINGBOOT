import 'package:flutter/material.dart';
import 'services/api_service.dart';
import 'services/medicine_log.dart';

class MissedMedicinePage extends StatefulWidget {
  @override
  State<MissedMedicinePage> createState() => _MissedMedicinePageState();
}

class _MissedMedicinePageState extends State<MissedMedicinePage> {
  late Future<List<MedicineLog>> futureData;

  @override
  void initState() {
    super.initState();
    _loadData();
  }

  void _loadData() {
    futureData = ApiService.getMissedMedicines();
  }

  Future<void> _refresh() async {
    setState(() {
      _loadData();
    });
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: Colors.grey[100],
      appBar: AppBar(
        title: Text("Missed Medicines"),
        backgroundColor: Colors.redAccent,
        elevation: 0,
      ),
      body: RefreshIndicator(
        onRefresh: _refresh,
        child: FutureBuilder<List<MedicineLog>>(
          future: futureData,
          builder: (context, snapshot) {
            if (snapshot.connectionState == ConnectionState.waiting) {
              return Center(child: CircularProgressIndicator());
            }

            if (snapshot.hasError) {
              return Center(child: Text(" Error loading data"));
            }

            final rawData = snapshot.data ?? [];

            final data = rawData.where((log) {
              return log.medicineName != null &&
                  log.medicineName.trim().toLowerCase() != "unknown";
            }).toList();

            if (data.isEmpty) {
              return ListView(
                children: [
                  SizedBox(height: 200),
                  Center(
                    child: Text(
                      " No missed medicines!",
                      style: TextStyle(fontSize: 18),
                    ),
                  ),
                ],
              );
            }

            return ListView.builder(
              padding: EdgeInsets.all(12),
              itemCount: data.length,
              itemBuilder: (context, index) {
                final item = data[index];
                return _card(item, data);
              },
            );
          },
        ),
      ),
    );
  }

  Widget _card(MedicineLog log, List<MedicineLog> list) {
    return Card(
      elevation: 5,
      margin: EdgeInsets.only(bottom: 12),
      shape: RoundedRectangleBorder(borderRadius: BorderRadius.circular(16)),
      child: ListTile(
        contentPadding: EdgeInsets.all(12),

        leading: CircleAvatar(
          radius: 25,
          backgroundColor: Colors.redAccent,
          child: Icon(Icons.warning, color: Colors.white),
        ),

        title: Text(
          log.medicineName,
          style: TextStyle(fontWeight: FontWeight.bold, fontSize: 16),
        ),

        subtitle: Padding(
          padding: const EdgeInsets.only(top: 5),
          child: Text(
            log.scheduledTime != null
                ? "Missed at: ${_formatDate(log.scheduledTime!)}"
                : "Time not available",
            style: TextStyle(color: Colors.grey[700]),
          ),
        ),

        trailing: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            Icon(Icons.error, color: Colors.red),
            SizedBox(height: 8),

            GestureDetector(
              onTap: () => _confirmDelete(log, list),
              child: Icon(Icons.delete, color: Colors.black54),
            ),
          ],
        ),
      ),
    );
  }

  String _formatDate(DateTime dt) {
    return "${dt.day}/${dt.month}/${dt.year}  ${dt.hour}:${dt.minute.toString().padLeft(2, '0')}";
  }

  void _confirmDelete(MedicineLog log, List<MedicineLog> list) {
    showDialog(
      context: context,
      builder: (_) => AlertDialog(
        title: Text("Delete"),
        content: Text("Are you sure you want to delete this record?"),
        actions: [
          TextButton(
            onPressed: () => Navigator.pop(context),
            child: Text("Cancel"),
          ),
          TextButton(
            onPressed: () async {
              Navigator.pop(context);

              await ApiService.deleteLog(log.id);

              setState(() {
                list.remove(log);
              });

              ScaffoldMessenger.of(
                context,
              ).showSnackBar(SnackBar(content: Text("Deleted successfully")));
            },
            child: Text("Delete", style: TextStyle(color: Colors.red)),
          ),
        ],
      ),
    );
  }
}
