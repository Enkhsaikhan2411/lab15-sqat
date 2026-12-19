# Review: PR #1 (feature/multiply-divide)

Review хийсэн AI: Claude. Diff: `Calculator.java`, `CalculatorTest.java`. Checklist: `review-checklist.md`.

## Олдвор ба шийдвэр

| № | Мөр | Чиглэл | Олдвор | Шийдвэр | Үндэслэл |
|---|---|---|---|---|---|
| 1 | `Calculator.java:22` | Зөв байдал (BVA) | `multiply` нь `Integer.MAX_VALUE * 2` үед халж, алдаагүй буруу утга (`-2`) буцаана. Тест байхгүй, PR-ын тайлбарт дурдаагүй | Зөвшөөрсөн | `Math.multiplyExact`-аар сольж, халалтад `ArithmeticException` шиднэ. 2 тест нэмсэн (`multiplyMaxByOne`, `multiplyOverflowThrows`) |
| 2 | `Calculator.java:30` | Зөв байдал (BVA) | `divide(Integer.MIN_VALUE, -1)` нь халж `MIN_VALUE` буцаана | Хэсэгчлэн зөвшөөрсөн | Java 17 дээр `Math.divideExact` байхгүй. Тусдаа хамгаалалт нэмбэл PR томорно, тиймээс энэ тохиолдлыг Javadoc-д тэмдэглэсэн, засвар нь дараагийн PR-д |
| 3 | `Calculator.java:28` | Дизайн | Java-д бүхэл тооны 0-д хуваахад `ArithmeticException` шиддэг. `IllegalArgumentException` сонгосон нь уялдаа муутай юу? | Няцаасан | `IllegalArgumentException` нь буруу аргумент гэдгийг илүү тодорхой хэлнэ, мессеж нь тодорхой, тест нь төрөл болон мессежийг шалгана. Хоёр сонголт хоёулаа зөв тул одоогийн шийдлийг хадгалсан |
| 4 | `results/` | Процесс | PR-д кодоос гадна `results/*.txt` орсон, PR төвлөрөл муу | Няцаасан | Handout Хэсэг 1-ийн `results/` файлыг PR #1-д нэмэхийг шаарддаг |

## Ерөнхий дүгнэлт

Нэршил (`multiply`, `divide`), тестийн нэр (camelCase), exception-ийн тест, PR-ын тайлбар (юу, яагаад, хэрхэн тестэлсэн) нь checklist-ийн дагуу хангалттай. Гол эрсдэл нь `int`-ийн хязгаараас халах (олдвор 1, 2), нэгийг нь засаж, нөгөөг баримтжуулсан.
