package me.mioclient;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.awt.Color;
import me.mioclient.m..1j6Lftoh5VGhPR9gx8QueXPF6GC77KO8g8SpN8AQ0FPNI9fg7lXpPpbFSRbK41YvwoEWSA0UuegIqobPw1LKiGwGSANuSkSGo;
import me.mioclient.m..RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82;
import me.mioclient.m..URmAkB1gzEbp8basfn0vsne4s2gkDNZKNzGARF9S5Owfpc9XVHZ7dIICKUPBg5EvuVdaNw81BvSmvCDjbFwRyexjITVNaEs2y;
import me.mioclient.m..fpUgGk3pCMSmT0cRNs5wjYfZ7LapbeoSAtFrNrO9WaVeW1tFU8MRizvpyTBQKKXVOln66WzHj93QB2KBOYFr0wxwsk1T1qV45;
import me.mioclient.m..hXF9Wica9zBZra21yH7jvRILZV3NL1s1tn9k83EJ1cXMIssxQ12KyDEFnOA2kEduqS1D7d6n67KLulHSKFZhhzV5bniUilG1G;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL32C;

public final class m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge
   implements RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82 {
   public static final URmAkB1gzEbp8basfn0vsne4s2gkDNZKNzGARF9S5Owfpc9XVHZ7dIICKUPBg5EvuVdaNw81BvSmvCDjbFwRyexjITVNaEs2y m$$YkyyJIBLlDS6eDphfBDFBaffPthycUjQSAlfDrKB9xraKoZgQP9iFQ7gv9H4RzK8tCKzz8zACnSRKfYa98xO3HgpIfGYIMOlS = URmAkB1gzEbp8basfn0vsne4s2gkDNZKNzGARF9S5Owfpc9XVHZ7dIICKUPBg5EvuVdaNw81BvSmvCDjbFwRyexjITVNaEs2y.m$$0ly4isl9mzmwmWPbHwURy1txlOD9vXveQrqodCESzpEM1DuvZ52j6LTeqldbZZy89V2Hgudo82FPF5ov7e6wtubTXjTdLf8ng();
   public static MatrixStack m$$adM2mmKxuICWH4dFdP7fsiYAg05Dbrxu4yrDlp1ropnHVPJHX1GhQflHlJqDWcEmyiWU17woLGg3mQ7WiSZWDQgf4igVRfFSS;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;

   public static void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      1j6Lftoh5VGhPR9gx8QueXPF6GC77KO8g8SpN8AQ0FPNI9fg7lXpPpbFSRbK41YvwoEWSA0UuegIqobPw1LKiGwGSANuSkSGo var0
   ) {
      m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(
         var0.m$$VqDc0eTAgzOPC4IU6WwZsiqEa0qk7QNmclpi6XPMtzLLBOqLUU9iWXMcrWVjw6jLdGlqrsVBwx7XuPXLTWk6HGDHuk8aGSTUx()
      );
   }

   public static void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(Vec3d var0, Color var1) {
      Camera var2 = m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1773.method_19418();
      Vec3d var3 = new Vec3d(0.0, 0.0, 1.0);
      var3 = var3.method_1037(-((float)Math.toRadians(var2.method_19329())));
      var3 = var3.method_1024(-((float)Math.toRadians(var2.method_19330())));
      var3 = var3.method_1019(
         m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.method_1561().field_4686.method_19326()
      );
      m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(var3, var0, var1);
   }

   public static Vector3f m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      float var0, float var1, float var2
   ) {
      Vector3f var3 = new Vector3f(var0, var1, var2);
      Matrix4f var4 = m$$adM2mmKxuICWH4dFdP7fsiYAg05Dbrxu4yrDlp1ropnHVPJHX1GhQflHlJqDWcEmyiWU17woLGg3mQ7WiSZWDQgf4igVRfFSS.method_23760().method_23761();
      Matrix4f var5 = RenderSystem.getProjectionMatrix();
      Matrix4f var6 = new Matrix4f(var5).mul(var4);
      Matrix4f var7 = new Matrix4f(var6).invert();
      Vector4f var8 = var6.transform(new Vector4f(var3, 1.0F));
      if (var8.w < 0.0F) {
         Vector2f var9 = new Vector2f(var8.x, var8.y).div(var8.w).normalize();
         if (var9.x != 0.0F && var9.y != 0.0F) {
            float var10 = Math.min(1.0F / Math.abs(var9.x), 1.0F / Math.abs(var9.y));
            Vector2f var11 = new Vector2f(var9.x * var10, var9.y * var10);
            Vector4f var12 = new Vector4f(var11.x, var11.y, var8.z / var8.w, 1.0F);
            var12.mul(var7);
            return var12.w == 0.0F ? var3 : new Vector3f(var12.x, var12.y, var12.z).div(var12.w);
         } else {
            return var3;
         }
      } else {
         return var3;
      }
   }

   public static void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(Vec3d var0, Vec3d var1, Color var2) {
      m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
         var0.field_1352, var0.field_1351, var0.field_1350, var2, true, false
      );
      m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
         var1.field_1352, var1.field_1351, var1.field_1350, var2, true, true
      );
   }

   public static void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      double var0, double var2, double var4, Color var6
   ) {
      m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(var0, var2, var4, var6, false, false);
   }

   public static void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      double var0, double var2, double var4, Color var6, boolean var7, boolean var8
   ) {
      if (var7) {
         var0 = (float)(
            var0
               - m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.method_1561()
                  .field_4686
                  .method_19326()
                  .method_10216()
         );
         var2 = (float)(
            var2
               - m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.method_1561()
                  .field_4686
                  .method_19326()
                  .method_10214()
         );
         var4 = (float)(
            var4
               - m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.method_1561()
                  .field_4686
                  .method_19326()
                  .method_10215()
         );
      }

      if (var8) {
         Vector3f var9 = m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
            (float)var0, (float)var2, (float)var4
         );
         var0 = var9.x;
         var2 = var9.y;
         var4 = var9.z;
      }

      m$$YkyyJIBLlDS6eDphfBDFBaffPthycUjQSAlfDrKB9xraKoZgQP9iFQ7gv9H4RzK8tCKzz8zACnSRKfYa98xO3HgpIfGYIMOlS.method_56824(
            m$$adM2mmKxuICWH4dFdP7fsiYAg05Dbrxu4yrDlp1ropnHVPJHX1GhQflHlJqDWcEmyiWU17woLGg3mQ7WiSZWDQgf4igVRfFSS.method_23760(),
            (float)var0,
            (float)var2,
            (float)var4
         )
         .method_39415(var6.hashCode());
   }

   public static void m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(MatrixStack var0) {
      m$$YkyyJIBLlDS6eDphfBDFBaffPthycUjQSAlfDrKB9xraKoZgQP9iFQ7gv9H4RzK8tCKzz8zACnSRKfYa98xO3HgpIfGYIMOlS.m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
         DrawMode.field_29344, VertexFormats.field_1576
      );
      m$$adM2mmKxuICWH4dFdP7fsiYAg05Dbrxu4yrDlp1ropnHVPJHX1GhQflHlJqDWcEmyiWU17woLGg3mQ7WiSZWDQgf4igVRfFSS = var0;
   }

   public static void m$$0cBEPKLQ6ab3e3WeUfQruAmLQn3tNYkGsamIWSNohC86wrKuXbylyfyX42FkUVrpNF7Wyrt5ZwJsA75e04SfeymRi5xbu8gbI(float var0) {
      GL32C.glLineWidth(var0);
      GL32C.glLineWidth(var0);
      GL32C.glEnable(
         (
                  (int)(
                        12467L
                           - (
                              āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 & 65535
                           )
                     )
                     & 65535
               )
               << 16
            | (int)(
                  (
                        āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              >>> 16
                           & 65535
                     )
                     - 31334L
               )
               & 65535
      );
      hXF9Wica9zBZra21yH7jvRILZV3NL1s1tn9k83EJ1cXMIssxQ12KyDEFnOA2kEduqS1D7d6n67KLulHSKFZhhzV5bniUilG1G.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
         fpUgGk3pCMSmT0cRNs5wjYfZ7LapbeoSAtFrNrO9WaVeW1tFU8MRizvpyTBQKKXVOln66WzHj93QB2KBOYFr0wxwsk1T1qV45.m$$IqA9eTODQODqKnmjp1YKvoX78844y2boIQ3dD0Wp2TL2PaXokZ9iQj6kvTyqOovHbiayK8l1XdEyAUcDGznvR7qZexHWtEmIA()
      );
      m$$YkyyJIBLlDS6eDphfBDFBaffPthycUjQSAlfDrKB9xraKoZgQP9iFQ7gv9H4RzK8tCKzz8zACnSRKfYa98xO3HgpIfGYIMOlS.m$$zPcIAFBcd6UcuqQvRCrqNzWJkbTDnGIFde1HeInyvQMygaChyIfFfSVrf7ynroMxuheKMmOFt6fJC7fVIZA3DCWtlDAcGJuqY();
      GL32C.glLineWidth(1.0F);
   }
}
