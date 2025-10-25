# labseq

This project uses Quarkus, the Supersonic Subatomic Java Framework.

If you want to learn more about Quarkus, please visit its website: <https://quarkus.io/>.

## Running the application

You can run your application in dev mode that enables live coding using:

```shell script
./gradlew quarkusDev
```

Then go to <http://localhost:8080/labseq/n> to get the result of labseq where n is the index of sequence of labseq you want to compute.

The labseq – l(n) - sequence is defined as follows:

n=0 => l(0) = 0

n=1 => l(1) = 1

n=2 => l(2) = 0

n=3 => l(3) = 1

n>3 => l(n) = l(n-4) + l(n-3)

To view  Swagger REST API documentation go to <http://localhost:8080/q/swagger-ui/>.
