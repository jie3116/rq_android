package co.id.rqdf.rq_app.data

data class SummaryItem(
    val title: String,
    val value: String,
    val subtitle: String,
)

data class TimelineItem(
    val title: String,
    val description: String,
    val meta: String,
)

data class InvoiceItem(
    val invoiceNo: String,
    val description: String,
    val dueDate: String,
    val total: String,
    val remaining: String,
    val status: String,
)

object MockData {
    val parentSummary = listOf(
        SummaryItem("HAFALAN (ZIYADAH)", "An-Nisa': 2", "Progress hafalan terbaru"),
        SummaryItem("TOTAL TAGIHAN", "Rp 350.000", "Belum lunas"),
        SummaryItem("STATUS", "Peserta Majelis Ta'lim", "Role aktif"),
        SummaryItem("KELAS", "Sekolah Ummahat", "Kelas saat ini"),
    )

    val parentMenu = listOf("Keuangan", "Tahfidz / Bacaan", "Jadwal", "Nilai", "Absensi", "Perilaku")

    val parentInvoices = listOf(
        InvoiceItem("INV/20260303/01", "Infaq Kegiatan", "13 Mar 2026", "Rp 100.000", "Rp 100.000", "BELUM LUNAS"),
        InvoiceItem("INV/20260303/02", "Infaq Qurban", "13 Mar 2026", "Rp 100.000", "Rp 100.000", "BELUM LUNAS"),
        InvoiceItem("INV/20260303/03", "SPP Maret 2026", "13 Mar 2026", "Rp 150.000", "Rp 150.000", "BELUM LUNAS"),
    )

    val parentTimeline = listOf(
        TimelineItem("Setoran Hafalan", "An-Naba 1-20, nilai 90", "Hari ini"),
        TimelineItem("Absensi", "Status: Hadir", "Pagi ini"),
        TimelineItem("Transaksi", "SPP Juli dibayar Rp300.000", "2 hari lalu"),
        TimelineItem("Setoran Bacaan", "Tajwid: 2 kesalahan, nilai 88", "3 hari lalu"),
    )

    val majlisSummary = listOf(
        SummaryItem("HAFALAN", "3.2 Juz", "Terakhir: Yasin ayat 50"),
        SummaryItem("BACAAN", "89", "Rata-rata nilai bacaan"),
        SummaryItem("ABSENSI", "94%", "Hadir 47 dari 50"),
        SummaryItem("KEUANGAN", "Rp0", "Tidak ada tunggakan"),
    )

    val majlisActivities = listOf(
        TimelineItem("Senin 16:00", "Tajwid Dasar - Ustadzah A", "Ruang Kelas Majlis"),
        TimelineItem("Rabu 16:00", "Tahfidz - Ustadzah B", "Ruang Kelas Majlis"),
        TimelineItem("Jumat 16:00", "Fiqih Muslimah", "Aula"),
    )
}