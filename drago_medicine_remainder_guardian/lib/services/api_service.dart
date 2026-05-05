import 'dart:convert';
import 'package:http/http.dart' as http;
import '../services/medicine_log.dart';

class ApiService {

  static const String mode = "emulator";

  static String get baseUrl {
    switch (mode) {
      case "mobile":
        return "http://192.168.137.1:8081";
      case "emulator":
        return "http://10.0.2.2:8081";
      case "web":
        return "http://localhost:8081";
      default:
        return "http://localhost:8081";
    }
  }


  static String get addMed => "$baseUrl/Drago/Med/Add_Med";
  static String get getMed => "$baseUrl/Drago/Med/get_Med";

  static String get saveLog => "$baseUrl/api/medicine/log";
  static String get getLogs => "$baseUrl/api/medicine/all";
  static String get updateLogURL => "$baseUrl/api/medicine/update";
  static String get deleteLogURL => "$baseUrl/api/medicine/delete";

  static Future<List<MedicineLog>> getMissedMedicines() async {
    final url = Uri.parse(getLogs);

    final response = await http.get(url);

    print(" STATUS: ${response.statusCode}");
    print(" BODY: ${response.body}");

    if (response.statusCode == 200) {
      List data = jsonDecode(response.body);

      final now = DateTime.now();

      return data
          .map((e) => MedicineLog.fromJson(e))
          .where((log) =>
              log.status == "MISSED" &&
              log.scheduledTime != null &&
              log.scheduledTime!.isBefore(now))
          .toList()
        ..sort((a, b) =>
            b.scheduledTime!.compareTo(a.scheduledTime!)); // latest first
    } else {
      throw Exception("Failed to load data");
    }
  }
  static Future<void> deleteLog(int id) async {
    final url = Uri.parse("$deleteLogURL/$id");

    final response = await http.delete(url);

    print("DELETE STATUS: ${response.statusCode}");
    print("DELETE BODY: ${response.body}");

    if (response.statusCode != 200) {
      throw Exception("Delete failed");
    }
  }

  static Future<void> updateStatus(int id, String status) async {
    final url = Uri.parse("$updateLogURL/$id?status=$status");

    final response = await http.put(url);

    print("UPDATE STATUS: ${response.statusCode}");
  }

}