# Usuing this as notes and my implementations


## 🚀 💡 Getting Started
- Setup the maven project with dependencies - restassured,testng,Jackson Databind,Gson,javafaker,extendreports,lombok,apache common lang


## 📌Utility Creation 
### Utils package has all utility for the framework

- RestUtils for all api call
- data content reading from resources package through getTestData method

## 📌Notes
-testng with vscode didn't go well
- Base class with static block for reading json done

# Report
- Add the dependency extent report 
- Go to the documnetation and can increase the usuage 
![alt text](image.png)

# Data Faker
- Dependency --> <groupId>net.datafaker</groupId>
- Usuage Faker 

   -   faker.number().digits(10))
  - aker.name().fullName())
# Javers
- Usuage to what is the difference between two POJO - content wise
  - Usuage 
  - Javers javers = JaversBuilder.javers().build()
  - Diff diff = javers.comapre(obj1,obj2)
# POJI Library 
- Directly converting Excel value to POJO
- 
#### Prerequisites
- List required software, libraries, or tools (e.g., Node.js, Python 3.10)
- List required software, libraries, or tools (e.g., Node.js, Python 3.10)


# Credit
- Amod Mahajan
https://www.youtube.com/watch?v=ipeJa_Ayh5o&list=PL-a9eJ2NZlbRFnZbN8glYFGaEudds86-k&index=6