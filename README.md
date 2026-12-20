# Лаб 15: Git workflow, PR review, CI (F.CSA313)

Овог: Энхцог  Нэр: Энхсайхан  Оюутны код: B242270097  GitHub: Enkhsaikhan2411

Ганцаараа хийсэн (ганцаарчилсан хувилбар).

```
openjdk version "26.0.2.1" 2026-08-18
OpenJDK Runtime Environment Temurin-26.0.2.1+1 (build 26.0.2.1+1)
OpenJDK 64-Bit Server VM Temurin-26.0.2.1+1 (build 26.0.2.1+1, mixed mode, sharing)
Apache Maven 3.9.9 (8e8579a9e76f7d015ee5ec7bfcdc97d260186937)
Maven home: C:\tools\apache-maven-3.9.9
Java version: 26.0.2.1, vendor: Eclipse Adoptium, runtime: C:\Program Files\Eclipse Adoptium\jdk-26.0.2.101-hotspot
Default locale: en_US, platform encoding: UTF-8
OS name: "windows 11", version: "10.0", arch: "amd64", family: "windows"
```

(`results/versions.txt`, WARNING мөрүүдийг хасав.) CI нь `ci.yml`-ийн дагуу Java 17 дээр ажилладаг, локал нь Java 26. Хоёулаа ногоон.

## AI-ийн оролцоо

`multiply`, `divide`, `percentOf`-ийн тестүүд, `review-ai.md`, энэ README-г Claude-тай хамтран бичсэн. Git үйлдэл (branch, commit, push), PR нээх, review сэтгэгдэл бичих, хариулах, merge хийх, локал дээр `mvn verify` ажиллуулах нь миний хийсэн.

## Хэсэг 1: Хамгаалагдсан main

`protect-main` ruleset (Settings → Rules → Rulesets), Enforcement: Active, Bypass list хоосон, зорилт нь default branch (`main`).

- Restrict deletions
- Require a pull request before merging (Required approvals: 0, ганцаараа тул)
- Require status checks to pass: `build`, мөн Require branches to be up to date before merging
- Block force pushes

`main` руу шууд push хийхэд татгалзсан (`results/direct-push-rejected.txt`):

```
remote: error: GH013: Repository rule violations found for refs/heads/main.
remote: - Changes must be made through a pull request.
remote: - Required status check "build" is expected.
 ! [remote rejected] main -> main (push declined due to repository rule violations)
```

## Хэсэг 2-3: PR #1 ба review

PR #1: https://github.com/Enkhsaikhan2411/lab15-sqat/pull/1 (`multiply`, `divide`, тестүүдтэй, Squash and merge).

Review: PR-аа `review-checklist.md`-ээр 1 цагийн дараа шалгаж, мөр дээр сэтгэгдэл бичсэн. Мөн AI-аар review хийлгэсэн (`review-ai.md`).

| Олдвор | Checklist-ийн чиглэл | Авторын хариу |
|---|---|---|
| `multiply`: `Integer.MAX_VALUE * 2` халж `-2` буцаана, тест байхгүй | Зөв байдал (BVA) | Зассан: `Math.multiplyExact`, халалтад `ArithmeticException`, 2 тест нэмсэн (`multiplyMaxByOne`, `multiplyOverflowThrows`) |
| `divide(Integer.MIN_VALUE, -1)` халдаг, тест ба Javadoc-д байхгүй | Зөв байдал (BVA) | Хэсэгчлэн: Java 17 дээр `Math.divideExact` байхгүй тул Javadoc-д тэмдэглэсэн, засвар нь дараагийн PR |
| `IllegalArgumentException` vs Java-н ердийн `ArithmeticException` | Дизайн | Няцаасан: `IllegalArgumentException` нь буруу аргументыг илүү тодорхой хэлнэ, тест нь төрөл болон мессежийг шалгана |
| PR-д `results/*.txt` орсон | Процесс | Няцаасан: Хэсэг 1-ийн `results/` файлыг PR #1-д нэмэхийг handout шаарддаг (зөвхөн `review-ai.md`-д, PR-ын мөрөнд биш) |

Эхний гурав нь PR-ын мөр дээр сэтгэгдэл болсон. AI-ийн 4 олдвороос 2 нь няцаагдсан (50%), гэхдээ 4 олдвор нь статистик дүгнэлт хийхэд бага.

## Хэсэг 4: PR #2, улаан CI, ногоон болгох

PR #2: https://github.com/Enkhsaikhan2411/lab15-sqat/pull/2 (3 commit: улаан, улаан, ногоон).

| Commit | CI | Хаалга |
|---|---|---|
| `64f0888` feat: percent (deliberately bad) | улаан | Checkstyle |
| `f39e776` style: fix Checkstyle violations in percentOf | улаан | JaCoCo |
| `5caf029` test: cover percentOf including zero denominator | ногоон | бүгд |

**1-р commit: Checkstyle (`results/pr2-1-checkstyle.txt`)**

```
[ERROR] ...Calculator.java:36:19: Name 'Percent_Of' must match pattern '^[a-z][a-zA-Z0-9]*$'. [MethodName]
[ERROR] ...Calculator.java:37:9: 'if' construct must use '{}'s. [NeedBraces]
[ERROR] ...Calculator.java:38:17: '*' is not followed by whitespace. [WhitespaceAround]
[ERROR] ...Calculator.java:38:17: '*' is not preceded with whitespace. [WhitespaceAround]
[ERROR] ...Calculator.java:38:23: '/' is not followed by whitespace. [WhitespaceAround]
[ERROR] ...Calculator.java:38:23: '/' is not preceded with whitespace. [WhitespaceAround]
[INFO] There are 6 errors reported by Checkstyle 9.3 with checkstyle.xml ruleset.
[ERROR] Failed to execute goal ...maven-checkstyle-plugin:3.3.1:check (checkstyle-check) ...: You have 6 Checkstyle violations.
```

Энэ логт JaCoCo-гийн мөр байхгүй. Шалтгаан нь Maven-ийн lifecycle: Checkstyle нь `validate` үе шатанд (compile, test-ээс өмнө) холбогдсон, JaCoCo-гийн `report` ба `check` нь `verify` үе шатанд. Maven нэг plugin унатал дараагийн үе шатуудыг ажиллуулахгүй, тиймээс Checkstyle унахад тест болон JaCoCo хүртэл хүрээгүй.

**2-р commit: JaCoCo (`results/pr2-2-coverage.txt`)**

```
[INFO] You have 0 Checkstyle violations.
[INFO] Tests run: 15, Failures: 0, Errors: 0, Skipped: 0
[WARNING] Rule violated for bundle lab15-review-ci: lines covered ratio is 0.70, but expected minimum is 0.80
[INFO] BUILD FAILURE
```

Хэв маяг засагдсан, 15 тест ногоон, харин `percentOf` тестгүй тул хамралт 0.70 болж 3-р хаалга унав.

**3-р commit: ногоон (`results/pr2-3-green.txt`)**

```
[INFO] You have 0 Checkstyle violations.
[INFO] Tests run: 18, Failures: 0, Errors: 0, Skipped: 0
[INFO] All coverage checks have been met.
[INFO] BUILD SUCCESS
```

`percentOf`-д 3 тест (энгийн, 100%-аас их, `b == 0`) нэмж хамралтыг 0.80-аас дээш гаргав. PR-ын Checks түүхэнд commit бүрийн улаан, улаан, ногоон төлөв хадгалагдсан.

## Дүгнэлт

Review нь CI-ийн барьж чадахгүй зүйлийг олсон: `multiply`-ийн халалт, `divide`-ийн хязгаарын утга нь хэв маяг ч, хамралтын хувь ч биш, харин утгын алдаа бөгөөд зөвхөн нэг хүн "энд юу болох вэ" гэж асуувал л гардаг. Харин CI нь хүн ойр ойрхон алддаг зүйлийг ямар ч гэсэн барьсан: нэршил, `{}`, зайг Checkstyle хормын дотор шалгаж, тестгүй кодыг JaCoCo-ийн 80%-ийн хаалга зогсоосон. Хоёр хаалгыг нэг нэгээр нь унагаж үзэхэд улаан CI-тай PR-д Merge товч түгжигдэж, ruleset нь үнэхээр хамгаалж байгааг нүдээр харсан. Лекц 15-ын "жижиг PR, түргэн эргэлт" зарчим надад батлагдсан: PR #2 нь жижиг тул гурван commit тус бүрийн CI-ийн хариу хэдхэн минутад ирж, ямар хаалга унасан нь шууд ойлгогдсон. PR #1 нь `results/` файлуудтай болоод томорсон тул review хийхэд илүү хэцүү байлаа. Ганцаараа review хийх нь сул тал: би өөрийн кодыг өөрөө шалгадаг тул AI-ийн review нэмж хэрэгтэй болсон, гэхдээ AI-ийн 4 олдвороос 2 нь няцаагдсан тул олдвор бүрийг "энэ үнэхээр асуудал мөн үү" гэж шалгах хэрэгтэй. Энэ процессыг курсын төслүүддээ хэрэглэнэ: `main`-ийг хамгаалж, CI-д Checkstyle болон хамралтын хаалга тавьж, бага PR-аар ажиллана.
