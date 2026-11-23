# Project kaise chalayein

1. GitHub checkout mein `peopleops/` folder kholein. ZIP se chalane ke liye extracted folder kholein jahan `pom.xml` hai.
2. Address bar mein `powershell` type karke Enter dabayein.
3. `java -version` se JDK check karein. Java 21/25 LTS recommended; supplied build Java 27 par verify hua.
4. Apna admin password set karein (12 se 64 characters):

```powershell
$env:HRMS_ADMIN_PASSWORD = 'Apna-Strong-Password-Yahan-123!'
.\mvnw.cmd spring-boot:run
```

5. Browser mein http://localhost:8080 kholein.
6. Username `admin` aur upar set kiya password se login karein.
7. Department → Employee → Access management se employee account banayein.
8. Employee login se attendance aur leave try karein. Admin/HR login se leave approve karein.

Data `data` folder mein save hota hai. Har baar isi `hrms` folder se application chalayein. Agli baar pehle se banaya admin password hi chalega; environment variable badalne se password reset nahi hota.

Code change karke rebuild:

```powershell
.\mvnw.cmd package
java -jar target/hrms-1.0.0.jar
```

Pehli build mein internet chahiye. Port busy ho toh `$env:PORT='8081'` set karein aur http://localhost:8081 kholein. Stop karne ke liye Ctrl+C.

Detailed modules, architecture, MySQL setup aur limitations README.md mein hain.
