# Jawaban Week 4 Lab — Spring MVC (Controller, Model & Thymeleaf)

Tanggal: 16 Februari 2026  
Nama: (isi nama kamu)  
NIM: (isi NIM)  
Kelas: (isi kelas)  

---

## Latihan 1

### Eksperimen 1: @Controller vs @RestController
- /test/view → Muncul halaman HTML (template `test.html`) dengan teks **"Ini dari @Controller"**
- /test/text → Muncul teks langsung di browser: **"Ini dari @Controller + @ResponseBody → text langsung"**
- Perbedaan: `/test/view` merender **template/view**, sedangkan `/test/text` mengembalikan **response body** (text langsung).

Kesimpulan:
- `@Controller` tanpa `@ResponseBody` → return **nama template (view)**  
- `@Controller` dengan `@ResponseBody` → return **data langsung (text/JSON)**

---

### Eksperimen 2: Template Tidak Ada
- Apakah berhasil? **Tidak**
- HTTP Status code: **500 Internal Server Error**
- Error message (umum): **Whitelabel Error Page** / **TemplateInputException** (template tidak ditemukan)

Kesimpulan: Jika Controller return nama view yang tidak ada, Spring mengembalikan error **500** karena **Thymeleaf gagal menemukan template**.

---

### Eksperimen 3: @RequestParam vs @PathVariable

| URL | Hasil |
|---|---|
| /greet | Selamat Pagi, Mahasiswa! |
| /greet?name=Budi | Selamat Pagi, Budi! |
| /greet?name=Budi&waktu=Siang | Selamat Siang, Budi! |
| /greet/Ani | Halo, Ani! |
| /greet/Ani/detail | Halo, Ani! |
| /greet/Ani/detail?lang=EN | Hello, Ani! |

- URL yang pakai `@RequestParam`: `/greet`, `/greet?name=...`, `/greet?name=...&waktu=...`, `/greet/{name}/detail?lang=...`
- URL yang pakai `@PathVariable`: `/greet/{name}`, `/greet/{name}/detail`
- URL yang pakai keduanya: `/greet/{name}/detail?lang=...`

---

### Eksperimen 4: About & Category Summary
- About page: `GET /about` (AboutController + about.html)
- Category summary: `GET /products/categories` + method `getAllCategories()` di ProductService + template `product/categories.html`

---

## Pertanyaan Refleksi — Latihan 1
1. **Perbedaan `@Controller` dan `@RestController`?**  
   `@Controller` untuk render **HTML view** (Thymeleaf). `@RestController` untuk return **data langsung** (JSON/String) sebagai API.
2. **Keuntungan template `product/list.html` reusable?**  
   Mengurangi duplikasi, konsisten, mudah maintenance.
3. **Kenapa Controller inject `ProductService`?**  
   Separation of concerns, mudah testing, mudah ganti data source (nanti DB) tanpa ubah Controller.
4. **Bedanya `model.addAttribute(...)` vs return data langsung?**  
   `addAttribute` untuk kirim data ke **view/template**, sedangkan return langsung untuk **API response**.
5. **Jika buka `/products/abc`?**  
   Umumnya **400 Bad Request** karena Spring tidak bisa konversi `abc` ke `Long` (`@PathVariable Long id`).
6. **Keuntungan `@RequestMapping("/products")` di class?**  
   Path lebih rapi, tidak repetitif, mudah refactor.
7. **Arti “Model” (minimal 2):**  
   - `Model` parameter controller: container key-value untuk view  
   - package `model/` + class `Product`: data class/POJO  
   - service/model layer: logika bisnis/data processing

---

## Latihan 2

### Eksperimen 1: Fragment Tidak Ada
- Apakah error? **Ya**
- Error message: Thymeleaf error / TemplateInputException (fragment tidak ditemukan)

Kesimpulan: Jika nama fragment salah, Thymeleaf akan **gagal merender template** (biasanya 500).

---

### Eksperimen 2: Static Resource Path
- Jika ganti ke `href="/css/style.css"` → CSS biasanya tetap bekerja (jika app di root context).
- Jika path CSS salah → halaman tetap tampil, tapi CSS tidak ter-load (lihat 404 di network).

Kesimpulan:
- `th:href="@{}"` lebih baik karena **mengikuti context path** dan URL generation konsisten.
- Jika file CSS tidak ada, **halaman tidak error**, tapi **style tidak diterapkan**.

---

## Pertanyaan Refleksi — Latihan 2
1. Fragment membuat navbar/footer reusable, UI konsisten, ubah 1 tempat berlaku di semua halaman.
2. `static/` untuk asset yang disajikan langsung (CSS/JS/img), `templates/` untuk HTML yang dirender Thymeleaf.
3. `th:replace` mengganti elemen host dengan fragment; `th:insert` menyisipkan fragment di dalam elemen host.
4. `@{}` untuk URL yang benar saat ada context path dan parameter encoding.
5. Jika `new ProductService()` di Controller: tidak pakai DI, sulit testing/mocking, dan lifecycle tidak dikelola Spring.

---

