class MedicineLog {
  final int id;
  final String medicineName;
  final DateTime? scheduledTime;
  final bool? taken;
  final String status;

  MedicineLog({
    required this.id,
    required this.medicineName,
    required this.scheduledTime,
    required this.taken,
    required this.status,
  });

  factory MedicineLog.fromJson(Map<String, dynamic> json) {
    return MedicineLog(
      id: json['id'],
      medicineName: json['medicineName'],
      scheduledTime: json['scheduledTime'] != null
          ? DateTime.parse(json['scheduledTime'])
          : null,
      taken: json['taken'],
      status: json['status'],
    );
  }
}