package Datos;
import Model.ConfiguracionMorosidad;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ConfiguracionMorosidadDAO {

    // ==========================
    // OBTENER CONFIGURACIÓN
    // ==========================
    public ConfiguracionMorosidad obtener() throws Exception {

        String sql = """
            SELECT *
            FROM configuracion_morosidad
            ORDER BY id DESC
            LIMIT 1
            """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            if (rs.next()) {

                ConfiguracionMorosidad c =
                    new ConfiguracionMorosidad();

                c.setId(
                    rs.getInt("id")
                );

                c.setMontoBase(
                    rs.getDouble("monto_base")
                );

                c.setMontoPorDia(
                    rs.getDouble("monto_por_dia")
                );

                c.setDiasGracia(
                    rs.getInt("dias_gracia")
                );

                c.setAcumulativa(
                    rs.getInt("acumulativa") == 1
                );

                return c;
            }

        } catch (Exception e) {

            throw new Exception(
                "Error al obtener la configuración de morosidad.",
                e
            );
        }

        return null;
    }

    // ==========================
    // GUARDAR CONFIGURACIÓN
    // ==========================
    public boolean guardar(
        ConfiguracionMorosidad configuracion
    ) throws Exception {

        String sql = """
            INSERT INTO configuracion_morosidad
            (
                monto_base,
                monto_por_dia,
                dias_gracia,
                acumulativa
            )
            VALUES (?, ?, ?, ?)
            """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps =
                con.prepareStatement(sql)
        ) {

            ps.setDouble(
                1,
                configuracion.getMontoBase()
            );

            ps.setDouble(
                2,
                configuracion.getMontoPorDia()
            );

            ps.setInt(
                3,
                configuracion.getDiasGracia()
            );

            ps.setInt(
                4,
                configuracion.isAcumulativa() ? 1 : 0
            );

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            throw new Exception(
                "Error al guardar la configuración de morosidad.",
                e
            );
        }
    }

    // ==========================
    // ACTUALIZAR CONFIGURACIÓN
    // ==========================
    public boolean actualizar(
        ConfiguracionMorosidad configuracion
    ) throws Exception {

        String sql = """
            UPDATE configuracion_morosidad
            SET
                monto_base = ?,
                monto_por_dia = ?,
                dias_gracia = ?,
                acumulativa = ?
            WHERE id = ?
            """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps =
                con.prepareStatement(sql)
        ) {

            ps.setDouble(
                1,
                configuracion.getMontoBase()
            );

            ps.setDouble(
                2,
                configuracion.getMontoPorDia()
            );

            ps.setInt(
                3,
                configuracion.getDiasGracia()
            );

            ps.setInt(
                4,
                configuracion.isAcumulativa() ? 1 : 0
            );

            ps.setInt(
                5,
                configuracion.getId()
            );

            int resultado =
                ps.executeUpdate();

            if (resultado == 0) {

                throw new Exception(
                    "La configuración no existe."
                );
            }

            return true;

        } catch (Exception e) {

            throw new Exception(
                "Error al actualizar la configuración de morosidad.",
                e
            );
        }
    }
}