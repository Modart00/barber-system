# Frontend baglantisi

Bu projede backend koduna dokunmadan Spring Boot'un static dosya servisinden yararlanildi.

Eklenen dosyalar:

- `src/main/resources/static/index.html`
- `src/main/resources/static/styles.css`
- `src/main/resources/static/app.js`

## Calistirma

Projeyi normal Spring Boot uygulamasi gibi baslatin:

```bash
./mvnw spring-boot:run
```

Windows PowerShell icin:

```powershell
.\mvnw.cmd spring-boot:run
```

Sonra tarayicida su adrese gidin:

```text
http://localhost:8080/
```

## API baglantisi

Frontend `fetch` ile ayni domain uzerinden backend endpointlerine istek atiyor:

- `GET/POST /customers`
- `GET/POST /employees`
- `GET/POST /operations`
- `GET/POST /appointments`
- `DELETE /customers/{id}`
- `DELETE /employees/{id}`
- `DELETE /operations/{id}`
- `DELETE /appointments/{id}`

Ayni Spring Boot portundan acildigi icin ekstra CORS ayari gerekmez.

## Tarih formati

HTML tarih secici `yyyy-MM-dd` verir, backend ise randevu icin `dd.MM.yyyy` bekliyor. Bu donusum `app.js` icinde otomatik yapiliyor.

## Dikkat

`CustomerController` icindeki update metodu `@PutMapping` kullanip `@PathVariable Long id` bekliyor, ancak path'te `{id}` yok. Bu yuzden frontend guncelleme eklemedi. Backend'e dokunmadan guvenli calisan kisimlar ekleme, listeleme ve silmedir.
