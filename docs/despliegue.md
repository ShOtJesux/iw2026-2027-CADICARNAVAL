# Despliegue en AWS Elastic Beanstalk

## Despliegue realizado

Despliegue de Carnaval de Cádiz en AWS Learner Lab el **27/12/2026**:

| Dato | Valor |
| --- | --- |
| Región | `us-east-1` |
| Aplicación | `cadicarnaval` |
| Entorno | `cadicarnaval-prod` |
| ID del entorno | `e-ywjmepcvah` |
| Plataforma | `Corretto 21 running on 64bit Amazon Linux 2023/4.14.9` |
| Versión desplegada | `v0.1.0` |
| Capacidad | Instancia única `t3.small` (`x86_64`) |
| Rol de servicio | `LabRole` |
| Perfil de instancia | `LabInstanceProfile` |
| Par de claves | `vockey` |

URL pública del entorno: [http://cadicarnaval-prod.eba-knwt5rui.us-east-1.elasticbeanstalk.com](http://cadicarnaval-prod.eba-knwt5rui.us-east-1.elasticbeanstalk.com)

## Construcción y paquete

El JAR de la versión `v0.1.0` se compiló desde la raíz del proyecto con Java 21:

```powershell
.\mvnw.cmd -B package -DskipTests
```

El paquete fuente de Elastic Beanstalk contiene el JAR `target/carnaval-0.0.1-SNAPSHOT.jar` en su raíz y un `Procfile` en la misma ubicación:

```text
web: java -jar carnaval-0.0.1-SNAPSHOT.jar
```

La etiqueta `v0.1.0` identifica la versión de aplicación en Elastic Beanstalk; el nombre del JAR corresponde a la versión Maven declarada en el proyecto.

## Configuración del entorno

Se activó el perfil `prod` mediante las propiedades de entorno de Elastic Beanstalk:

| Propiedad | Valor |
| --- | --- |
| `SPRING_PROFILES_ACTIVE` | `prod` |
| `DB_URL` | `jdbc:h2:mem:cadicarnaval` |
| `DB_USERNAME` | `sa` |
| `DB_PASSWORD` | Vacío |

El perfil se configura en `src/main/resources/application-prod.properties`. H2 está en memoria: sus datos se pierden al reiniciar o reemplazar la instancia. Esta configuración es para la demostración del despliegue y no proporciona persistencia para datos reales.

## Prueba de humo

1. En Elastic Beanstalk, confirma que `cadicarnaval-prod` aparece como **Ready/Healthy**.
2. Abre la [URL pública](http://cadicarnaval-prod.eba-knwt5rui.us-east-1.elasticbeanstalk.com) y verifica que carga la página de inicio.
3. Opcionalmente, desde PowerShell, comprueba el código HTTP:

   ```powershell
   (Invoke-WebRequest -Uri "http://cadicarnaval-prod.eba-knwt5rui.us-east-1.elasticbeanstalk.com" -UseBasicParsing).StatusCode
   ```

   La respuesta esperada es `200`.

## Vuelta atrás

Si la versión desplegada no supera la prueba de humo, abre **Elastic Beanstalk → Applications → cadicarnaval → Application versions**, selecciona la versión anterior conocida como estable y elige **Deploy** para el entorno `cadicarnaval-prod`. Espera a que el entorno vuelva a **Ready/Healthy** y repite la prueba de humo.
