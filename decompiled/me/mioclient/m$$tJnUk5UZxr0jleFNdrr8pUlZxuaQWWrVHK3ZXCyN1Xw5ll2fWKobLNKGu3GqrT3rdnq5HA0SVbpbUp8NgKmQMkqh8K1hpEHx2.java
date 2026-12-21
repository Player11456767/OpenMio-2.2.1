package me.mioclient;

import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.awt.Color;
import java.util.Comparator;
import java.util.List;
import me.mioclient.m..3uGlxJnK4aClGtUTJNrilivx89nsebkMXbJyRBOP2jtEWWH7KSwzaq81lBq5LufZpp6LAZVOsxRmARp2KpHDZdrrgmEr6kwoo;
import me.mioclient.m..RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82;
import me.mioclient.m..URmAkB1gzEbp8basfn0vsne4s2gkDNZKNzGARF9S5Owfpc9XVHZ7dIICKUPBg5EvuVdaNw81BvSmvCDjbFwRyexjITVNaEs2y;
import me.mioclient.m..fpUgGk3pCMSmT0cRNs5wjYfZ7LapbeoSAtFrNrO9WaVeW1tFU8MRizvpyTBQKKXVOln66WzHj93QB2KBOYFr0wxwsk1T1qV45;
import me.mioclient.m..g0hR7aOQHlJBpl52uHWuGTyo4ItjfIDYiBPoRi0jHn6KYFHC8W1cpUPjgW3MGo2rN5K178DEpfjyhUDFqjFHrBsnh8hwGH0yN;
import me.mioclient.m..hXF9Wica9zBZra21yH7jvRILZV3NL1s1tn9k83EJ1cXMIssxQ12KyDEFnOA2kEduqS1D7d6n67KLulHSKFZhhzV5bniUilG1G;
import me.mioclient.m..q8R0fRGl3tGqJFyADEZGjzlLrbblqsG6qMzg3xqLvc3zD8Jl2Lwzivk587sqCSELiOYS1SnPPMKuZaNEq95NoQFb3GhJKLMnA;
import me.mioclient.m..zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62;
import me.mioclient.m..1j6Lftoh5VGhPR9gx8QueXPF6GC77KO8g8SpN8AQ0FPNI9fg7lXpPpbFSRbK41YvwoEWSA0UuegIqobPw1LKiGwGSANuSkSGo.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
import me.mioclient.m..tJnUk5UZxr0jleFNdrr8pUlZxuaQWWrVHK3ZXCyN1Xw5ll2fWKobLNKGu3GqrT3rdnq5HA0SVbpbUp8NgKmQMkqh8K1hpEHx2.m..zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL32C;

public final class m$$tJnUk5UZxr0jleFNdrr8pUlZxuaQWWrVHK3ZXCyN1Xw5ll2fWKobLNKGu3GqrT3rdnq5HA0SVbpbUp8NgKmQMkqh8K1hpEHx2
   implements RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82 {
   public static final URmAkB1gzEbp8basfn0vsne4s2gkDNZKNzGARF9S5Owfpc9XVHZ7dIICKUPBg5EvuVdaNw81BvSmvCDjbFwRyexjITVNaEs2y m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP = URmAkB1gzEbp8basfn0vsne4s2gkDNZKNzGARF9S5Owfpc9XVHZ7dIICKUPBg5EvuVdaNw81BvSmvCDjbFwRyexjITVNaEs2y.m$$0ly4isl9mzmwmWPbHwURy1txlOD9vXveQrqodCESzpEM1DuvZ52j6LTeqldbZZy89V2Hgudo82FPF5ov7e6wtubTXjTdLf8ng();
   public static final URmAkB1gzEbp8basfn0vsne4s2gkDNZKNzGARF9S5Owfpc9XVHZ7dIICKUPBg5EvuVdaNw81BvSmvCDjbFwRyexjITVNaEs2y m$$qhfCqjzFIQILsfncqBUVE9H3iH2d53pzDvoIVgVUZ4nkJH6erOsOfu1fRawJOp51HU3FDgr44LRcaA9BDI4ctgQcPwZbLPgTB = URmAkB1gzEbp8basfn0vsne4s2gkDNZKNzGARF9S5Owfpc9XVHZ7dIICKUPBg5EvuVdaNw81BvSmvCDjbFwRyexjITVNaEs2y.m$$0ly4isl9mzmwmWPbHwURy1txlOD9vXveQrqodCESzpEM1DuvZ52j6LTeqldbZZy89V2Hgudo82FPF5ov7e6wtubTXjTdLf8ng();
   public static final List m$$QVP0gsk24pxeOcZvnlzUlD3LSGBhLe4F0OXwLtOjzsXyY08fhghD3115va3GhCiRHon80thqRx0oww0Oq7tXaCyfBnfDRX0FQ = new ObjectArrayList();
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;

   static {
      m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg.m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(
         m$$tJnUk5UZxr0jleFNdrr8pUlZxuaQWWrVHK3ZXCyN1Xw5ll2fWKobLNKGu3GqrT3rdnq5HA0SVbpbUp8NgKmQMkqh8K1hpEHx2.class
      );
      m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
         DrawMode.field_27382, VertexFormats.field_1576
      );
      m$$qhfCqjzFIQILsfncqBUVE9H3iH2d53pzDvoIVgVUZ4nkJH6erOsOfu1fRawJOp51HU3FDgr44LRcaA9BDI4ctgQcPwZbLPgTB.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
         DrawMode.field_29344, VertexFormats.field_1576
      );
   }

   public static void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      MatrixStack var0, Box var1, Color var2, float var3
   ) {
      if (var2.getAlpha() != 0) {
         if (!(var3 <= 0.0F)) {
            m$$QVP0gsk24pxeOcZvnlzUlD3LSGBhLe4F0OXwLtOjzsXyY08fhghD3115va3GhCiRHon80thqRx0oww0Oq7tXaCyfBnfDRX0FQ.add(
               zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
                  var0, var1, m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(var2), var3
               )
            );
         }
      }
   }

   public static void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 var0
   ) {
      Matrix4f var1 = var0.m$$47intHn7pQnresgcjyBQNFrnG2bD6It91S8u1EoxsBu535T0LYjAaSqlAJUNjhygU6PE8KATWamVaUs9km1zRS5zfxULalLbb;
      Matrix3f var2 = var0.m$$4mV71x6TnDXp6oZYX54aoSNictrBDI242SullAd3twzyQU7YpzqCpbyYiEIZ6ULJjlaj8sd1F2jHeQqsBmV9gsu7MgM3UtgyL;
      float var3 = (float)(
         var0.m$$i4yGEMk3sa48YZRGIaX8lxM7aqv99Ac60qplWkw6khqrYq0VpaQbkFhEIFiAsvsU1KNZorRlyuuBC3sdnnFDIZqxG0ePzAx2U.field_1323
            - m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.method_1561()
               .field_4686
               .method_19326()
               .method_10216()
      );
      float var4 = (float)(
         var0.m$$i4yGEMk3sa48YZRGIaX8lxM7aqv99Ac60qplWkw6khqrYq0VpaQbkFhEIFiAsvsU1KNZorRlyuuBC3sdnnFDIZqxG0ePzAx2U.field_1322
            - m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.method_1561()
               .field_4686
               .method_19326()
               .method_10214()
      );
      float var5 = (float)(
         var0.m$$i4yGEMk3sa48YZRGIaX8lxM7aqv99Ac60qplWkw6khqrYq0VpaQbkFhEIFiAsvsU1KNZorRlyuuBC3sdnnFDIZqxG0ePzAx2U.field_1321
            - m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.method_1561()
               .field_4686
               .method_19326()
               .method_10215()
      );
      float var6 = (float)(
         var0.m$$i4yGEMk3sa48YZRGIaX8lxM7aqv99Ac60qplWkw6khqrYq0VpaQbkFhEIFiAsvsU1KNZorRlyuuBC3sdnnFDIZqxG0ePzAx2U.field_1320
            - m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.method_1561()
               .field_4686
               .method_19326()
               .method_10216()
      );
      float var7 = (float)(
         var0.m$$i4yGEMk3sa48YZRGIaX8lxM7aqv99Ac60qplWkw6khqrYq0VpaQbkFhEIFiAsvsU1KNZorRlyuuBC3sdnnFDIZqxG0ePzAx2U.field_1325
            - m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.method_1561()
               .field_4686
               .method_19326()
               .method_10214()
      );
      float var8 = (float)(
         var0.m$$i4yGEMk3sa48YZRGIaX8lxM7aqv99Ac60qplWkw6khqrYq0VpaQbkFhEIFiAsvsU1KNZorRlyuuBC3sdnnFDIZqxG0ePzAx2U.field_1324
            - m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.method_1561()
               .field_4686
               .method_19326()
               .method_10215()
      );
      int var9 = var0.m$$EKAr7sgIHDfloeMQ3kzG7A2hJVLrt3UXGVdSxR2nm43EXAz9LxMfeat4WgQLZ8BbXGdxPIj34G5TtaGmkEcu3pZZAEzeaIv3y.hashCode();
      m$$qhfCqjzFIQILsfncqBUVE9H3iH2d53pzDvoIVgVUZ4nkJH6erOsOfu1fRawJOp51HU3FDgr44LRcaA9BDI4ctgQcPwZbLPgTB.method_22918(var1, var3, var4, var5)
         .method_39415(var9);
      m$$qhfCqjzFIQILsfncqBUVE9H3iH2d53pzDvoIVgVUZ4nkJH6erOsOfu1fRawJOp51HU3FDgr44LRcaA9BDI4ctgQcPwZbLPgTB.method_22918(var1, var6, var4, var5)
         .method_39415(var9);
      m$$qhfCqjzFIQILsfncqBUVE9H3iH2d53pzDvoIVgVUZ4nkJH6erOsOfu1fRawJOp51HU3FDgr44LRcaA9BDI4ctgQcPwZbLPgTB.method_22918(var1, var3, var4, var5)
         .method_39415(var9);
      m$$qhfCqjzFIQILsfncqBUVE9H3iH2d53pzDvoIVgVUZ4nkJH6erOsOfu1fRawJOp51HU3FDgr44LRcaA9BDI4ctgQcPwZbLPgTB.method_22918(var1, var3, var7, var5)
         .method_39415(var9);
      m$$qhfCqjzFIQILsfncqBUVE9H3iH2d53pzDvoIVgVUZ4nkJH6erOsOfu1fRawJOp51HU3FDgr44LRcaA9BDI4ctgQcPwZbLPgTB.method_22918(var1, var3, var4, var5)
         .method_39415(var9);
      m$$qhfCqjzFIQILsfncqBUVE9H3iH2d53pzDvoIVgVUZ4nkJH6erOsOfu1fRawJOp51HU3FDgr44LRcaA9BDI4ctgQcPwZbLPgTB.method_22918(var1, var3, var4, var8)
         .method_39415(var9);
      m$$qhfCqjzFIQILsfncqBUVE9H3iH2d53pzDvoIVgVUZ4nkJH6erOsOfu1fRawJOp51HU3FDgr44LRcaA9BDI4ctgQcPwZbLPgTB.method_22918(var1, var6, var4, var5)
         .method_39415(var9);
      m$$qhfCqjzFIQILsfncqBUVE9H3iH2d53pzDvoIVgVUZ4nkJH6erOsOfu1fRawJOp51HU3FDgr44LRcaA9BDI4ctgQcPwZbLPgTB.method_22918(var1, var6, var7, var5)
         .method_39415(var9);
      m$$qhfCqjzFIQILsfncqBUVE9H3iH2d53pzDvoIVgVUZ4nkJH6erOsOfu1fRawJOp51HU3FDgr44LRcaA9BDI4ctgQcPwZbLPgTB.method_22918(var1, var6, var7, var5)
         .method_39415(var9);
      m$$qhfCqjzFIQILsfncqBUVE9H3iH2d53pzDvoIVgVUZ4nkJH6erOsOfu1fRawJOp51HU3FDgr44LRcaA9BDI4ctgQcPwZbLPgTB.method_22918(var1, var3, var7, var5)
         .method_39415(var9);
      m$$qhfCqjzFIQILsfncqBUVE9H3iH2d53pzDvoIVgVUZ4nkJH6erOsOfu1fRawJOp51HU3FDgr44LRcaA9BDI4ctgQcPwZbLPgTB.method_22918(var1, var3, var7, var5)
         .method_39415(var9);
      m$$qhfCqjzFIQILsfncqBUVE9H3iH2d53pzDvoIVgVUZ4nkJH6erOsOfu1fRawJOp51HU3FDgr44LRcaA9BDI4ctgQcPwZbLPgTB.method_22918(var1, var3, var7, var8)
         .method_39415(var9);
      m$$qhfCqjzFIQILsfncqBUVE9H3iH2d53pzDvoIVgVUZ4nkJH6erOsOfu1fRawJOp51HU3FDgr44LRcaA9BDI4ctgQcPwZbLPgTB.method_22918(var1, var3, var7, var8)
         .method_39415(var9);
      m$$qhfCqjzFIQILsfncqBUVE9H3iH2d53pzDvoIVgVUZ4nkJH6erOsOfu1fRawJOp51HU3FDgr44LRcaA9BDI4ctgQcPwZbLPgTB.method_22918(var1, var3, var4, var8)
         .method_39415(var9);
      m$$qhfCqjzFIQILsfncqBUVE9H3iH2d53pzDvoIVgVUZ4nkJH6erOsOfu1fRawJOp51HU3FDgr44LRcaA9BDI4ctgQcPwZbLPgTB.method_22918(var1, var3, var4, var8)
         .method_39415(var9);
      m$$qhfCqjzFIQILsfncqBUVE9H3iH2d53pzDvoIVgVUZ4nkJH6erOsOfu1fRawJOp51HU3FDgr44LRcaA9BDI4ctgQcPwZbLPgTB.method_22918(var1, var6, var4, var8)
         .method_39415(var9);
      m$$qhfCqjzFIQILsfncqBUVE9H3iH2d53pzDvoIVgVUZ4nkJH6erOsOfu1fRawJOp51HU3FDgr44LRcaA9BDI4ctgQcPwZbLPgTB.method_22918(var1, var6, var4, var8)
         .method_39415(var9);
      m$$qhfCqjzFIQILsfncqBUVE9H3iH2d53pzDvoIVgVUZ4nkJH6erOsOfu1fRawJOp51HU3FDgr44LRcaA9BDI4ctgQcPwZbLPgTB.method_22918(var1, var6, var4, var5)
         .method_39415(var9);
      m$$qhfCqjzFIQILsfncqBUVE9H3iH2d53pzDvoIVgVUZ4nkJH6erOsOfu1fRawJOp51HU3FDgr44LRcaA9BDI4ctgQcPwZbLPgTB.method_22918(var1, var3, var7, var8)
         .method_39415(var9);
      m$$qhfCqjzFIQILsfncqBUVE9H3iH2d53pzDvoIVgVUZ4nkJH6erOsOfu1fRawJOp51HU3FDgr44LRcaA9BDI4ctgQcPwZbLPgTB.method_22918(var1, var6, var7, var8)
         .method_39415(var9);
      m$$qhfCqjzFIQILsfncqBUVE9H3iH2d53pzDvoIVgVUZ4nkJH6erOsOfu1fRawJOp51HU3FDgr44LRcaA9BDI4ctgQcPwZbLPgTB.method_22918(var1, var6, var4, var8)
         .method_39415(var9);
      m$$qhfCqjzFIQILsfncqBUVE9H3iH2d53pzDvoIVgVUZ4nkJH6erOsOfu1fRawJOp51HU3FDgr44LRcaA9BDI4ctgQcPwZbLPgTB.method_22918(var1, var6, var7, var8)
         .method_39415(var9);
      m$$qhfCqjzFIQILsfncqBUVE9H3iH2d53pzDvoIVgVUZ4nkJH6erOsOfu1fRawJOp51HU3FDgr44LRcaA9BDI4ctgQcPwZbLPgTB.method_22918(var1, var6, var7, var5)
         .method_39415(var9);
      m$$qhfCqjzFIQILsfncqBUVE9H3iH2d53pzDvoIVgVUZ4nkJH6erOsOfu1fRawJOp51HU3FDgr44LRcaA9BDI4ctgQcPwZbLPgTB.method_22918(var1, var6, var7, var8)
         .method_39415(var9);
   }

   @zU7OG2ZmK3j9w8beuBv9r3hTHBLd8MHcotjd4QIayurkpjBcjhRL3g219V8VLsf8LdcQyyCXjUaBV0FuuWwWXyGBmC841lZ62(
      m$$V2Krh115dTil6CiDCChVxOfigKboUspdAAlSAGlM4OpVZIlKf1g2UO0CWiplcxxbxwWvjLygNFDkENfQ5lr9gS5JL6cOWS6qa = -9999
   )
   public static void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk var0
   ) {
      m$$k8XynHOwrNYv11UwnJW4pEPQwRLvcjhKalvaKGCiUakDxoKNxYz2XK3sNDf7xp7L5qT2X8RvA2W774vLS2gouhOB0jdOBcOpB();
      GL20.glDepthRange(0.0, 0.1);
      q8R0fRGl3tGqJFyADEZGjzlLrbblqsG6qMzg3xqLvc3zD8Jl2Lwzivk587sqCSELiOYS1SnPPMKuZaNEq95NoQFb3GhJKLMnA.m$$k8XynHOwrNYv11UwnJW4pEPQwRLvcjhKalvaKGCiUakDxoKNxYz2XK3sNDf7xp7L5qT2X8RvA2W774vLS2gouhOB0jdOBcOpB();
      GL20.glDepthRange(0.0, 1.0);
   }

   public static Color m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(Color var0, float[] var1) {
      return new Color(
         (int)(var0.getRed() * var1[0]),
         (int)(var0.getGreen() * var1[1]),
         (int)(
            var0.getBlue()
               * var1[(
                        1436592059 >>> 16 & 65535
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 >>> 16
                              & 65535
                     )
                     << 16
                  | (1436592059 & 65535)
                        - (
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & 65535
                        )
                     & 65535]
         ),
         (int)(
            var0.getAlpha()
               * var1[(
                        (int)(
                              42937L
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
                           - 21917L
                     )
                     & 65535]
         )
      );
   }

   public static void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      MatrixStack var0, Box var1, Color var2
   ) {
      if (var2.getAlpha() != 0) {
         float var3 = (float)(
            var1.field_1323
               - m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.method_1561()
                  .field_4686
                  .method_19326()
                  .method_10216()
         );
         float var4 = (float)(
            var1.field_1322
               - m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.method_1561()
                  .field_4686
                  .method_19326()
                  .method_10214()
         );
         float var5 = (float)(
            var1.field_1321
               - m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.method_1561()
                  .field_4686
                  .method_19326()
                  .method_10215()
         );
         float var6 = (float)(
            var1.field_1320
               - m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.method_1561()
                  .field_4686
                  .method_19326()
                  .method_10216()
         );
         float var7 = (float)(
            var1.field_1325
               - m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.method_1561()
                  .field_4686
                  .method_19326()
                  .method_10214()
         );
         float var8 = (float)(
            var1.field_1324
               - m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.method_1561()
                  .field_4686
                  .method_19326()
                  .method_10215()
         );
         int var9 = m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(var2).hashCode();
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var3, var4, var5
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var6, var4, var5
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var6, var4, var8
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var3, var4, var8
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var3, var7, var5
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var6, var7, var5
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var6, var7, var8
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var3, var7, var8
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var3, var4, var5
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var3, var7, var5
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var6, var7, var5
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var6, var4, var5
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var6, var4, var5
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var6, var7, var5
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var6, var7, var8
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var6, var4, var8
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var3, var4, var8
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var6, var4, var8
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var6, var7, var8
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var3, var7, var8
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var3, var4, var5
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var3, var4, var8
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var3, var7, var8
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var3, var7, var5
            )
            .method_39415(var9);
      }
   }

   public static void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      MatrixStack var0, BlockPos var1, Color var2
   ) {
      m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(var0, new Box(var1), var2);
   }

   public static void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      MatrixStack var0, BlockPos var1, Color var2, float var3
   ) {
      m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(var0, new Box(var1), var2, var3);
   }

   public static void m$$k8XynHOwrNYv11UwnJW4pEPQwRLvcjhKalvaKGCiUakDxoKNxYz2XK3sNDf7xp7L5qT2X8RvA2W774vLS2gouhOB0jdOBcOpB() {
      hXF9Wica9zBZra21yH7jvRILZV3NL1s1tn9k83EJ1cXMIssxQ12KyDEFnOA2kEduqS1D7d6n67KLulHSKFZhhzV5bniUilG1G.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
         fpUgGk3pCMSmT0cRNs5wjYfZ7LapbeoSAtFrNrO9WaVeW1tFU8MRizvpyTBQKKXVOln66WzHj93QB2KBOYFr0wxwsk1T1qV45.m$$ex3E9Uqnm2SKgma03Hg9rvx8doMjvmpmicFgFPPSvJbpSVtUiB288ay3TQPlokB079oXcR0hq3QYBKq8XunpwhpYLDQXsKClT()
      );
      m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.m$$zPcIAFBcd6UcuqQvRCrqNzWJkbTDnGIFde1HeInyvQMygaChyIfFfSVrf7ynroMxuheKMmOFt6fJC7fVIZA3DCWtlDAcGJuqY();
      m$$QVP0gsk24pxeOcZvnlzUlD3LSGBhLe4F0OXwLtOjzsXyY08fhghD3115va3GhCiRHon80thqRx0oww0Oq7tXaCyfBnfDRX0FQ.sort(
         Comparator.comparing(var0x -> var0x.m$$ijYY4Qc5t83GePie1NGe2e8S2E8kHEm71L7eaMZKUdAEcIK8WRmCEbOCBZ9zi5GXGeBdex25R8JAjbPLwzQVnisaDli5hKFRH)
      );
      float var0 = 0.0F;

      for (zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 var2 : m$$QVP0gsk24pxeOcZvnlzUlD3LSGBhLe4F0OXwLtOjzsXyY08fhghD3115va3GhCiRHon80thqRx0oww0Oq7tXaCyfBnfDRX0FQ) {
         if (var2.m$$ijYY4Qc5t83GePie1NGe2e8S2E8kHEm71L7eaMZKUdAEcIK8WRmCEbOCBZ9zi5GXGeBdex25R8JAjbPLwzQVnisaDli5hKFRH != var0) {
            m$$Tgq0ztYyeblZflLJ3YaWeIMwrPk1UBnIby8sM7FmZY2AtMPwc74W8b6Ro3RM9cutkIX4QMvj2D1YGxAPmgZS3xx5olprJX105();
         }

         var0 = var2.m$$ijYY4Qc5t83GePie1NGe2e8S2E8kHEm71L7eaMZKUdAEcIK8WRmCEbOCBZ9zi5GXGeBdex25R8JAjbPLwzQVnisaDli5hKFRH;
         m$$VBwkgcl0rGho4ES7mWprsV2OzLphg9yLQNRYmPzcShJubmrcnxC6FlBD3OHXQSj46PZsrAly6NUrLD5MSMQardKMRD4yJDNDz(var0);
         m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(var2);
      }

      m$$QVP0gsk24pxeOcZvnlzUlD3LSGBhLe4F0OXwLtOjzsXyY08fhghD3115va3GhCiRHon80thqRx0oww0Oq7tXaCyfBnfDRX0FQ.clear();
      m$$Tgq0ztYyeblZflLJ3YaWeIMwrPk1UBnIby8sM7FmZY2AtMPwc74W8b6Ro3RM9cutkIX4QMvj2D1YGxAPmgZS3xx5olprJX105();
   }

   public static void m$$VBwkgcl0rGho4ES7mWprsV2OzLphg9yLQNRYmPzcShJubmrcnxC6FlBD3OHXQSj46PZsrAly6NUrLD5MSMQardKMRD4yJDNDz(float var0) {
      GL32C.glLineWidth(var0);
      GL32C.glEnable(
         (
                  1436594905 >>> 16 & 65535
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           >>> 16
                        & 65535
               )
               << 16
            | (1436594905 & 65535)
                  - (
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        & 65535
                  )
               & 65535
      );
      GL32C.glHint(
         1436614148
               - (
                  āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                     & 65535
               )
               + (
                  āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                        >>> 16
                     & 65535
               )
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁,
         (
               (
                        90620912
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              << 1
                     )
                     >>> 3
                  | (
                        90620912
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              << 1
                     )
                     << 29
            )
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
            ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
               >>> 1
      );
   }

   public static void m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
      MatrixStack var0, Box var1, Color var2
   ) {
      if (var2.getAlpha() != 0) {
         float var3 = (float)(
            var1.field_1323
               - m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.method_1561()
                  .field_4686
                  .method_19326()
                  .method_10216()
         );
         float var4 = (float)(
            var1.field_1322
               - m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.method_1561()
                  .field_4686
                  .method_19326()
                  .method_10214()
         );
         float var5 = (float)(
            var1.field_1321
               - m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.method_1561()
                  .field_4686
                  .method_19326()
                  .method_10215()
         );
         float var6 = (float)(
            var1.field_1320
               - m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.method_1561()
                  .field_4686
                  .method_19326()
                  .method_10216()
         );
         float var7 = (float)(
            var1.field_1325
               - m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.method_1561()
                  .field_4686
                  .method_19326()
                  .method_10214()
         );
         float var8 = (float)(
            var1.field_1324
               - m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.method_1561()
                  .field_4686
                  .method_19326()
                  .method_10215()
         );
         int var9 = var2.hashCode();
         int var10 = g0hR7aOQHlJBpl52uHWuGTyo4ItjfIDYiBPoRi0jHn6KYFHC8W1cpUPjgW3MGo2rN5K178DEpfjyhUDFqjFHrBsnh8hwGH0yN.m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(
            var2, 0
         );
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var3, var4, var5
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var6, var4, var5
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var6, var4, var8
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var3, var4, var8
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var3, var4, var5
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var3, var7, var5
            )
            .method_39415(var10);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var6, var7, var5
            )
            .method_39415(var10);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var6, var4, var5
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var6, var4, var5
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var6, var7, var5
            )
            .method_39415(var10);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var6, var7, var8
            )
            .method_39415(var10);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var6, var4, var8
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var3, var4, var8
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var6, var4, var8
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var6, var7, var8
            )
            .method_39415(var10);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var3, var7, var8
            )
            .method_39415(var10);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var3, var4, var5
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var3, var4, var8
            )
            .method_39415(var9);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var3, var7, var8
            )
            .method_39415(var10);
         m$$6mO8kXVXkUPXbA8q17xu4RscWY4QvXSlt7pSjF6cXlchsnn22GaQXQt5F4Oy9J7ZAHf8zCuh8p7v0IEDTfyQ18GgL2MVg26EP.method_22918(
               var0.method_23760().method_23761(), var3, var7, var5
            )
            .method_39415(var10);
      }
   }

   public static Color m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(Color var0) {
      return m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
         var0,
         3uGlxJnK4aClGtUTJNrilivx89nsebkMXbJyRBOP2jtEWWH7KSwzaq81lBq5LufZpp6LAZVOsxRmARp2KpHDZdrrgmEr6kwoo.m$$YRbUM6tecPtUDY7DSPZVtONHRhV70ipxncY5snxpVCpJ34uRutjOiX7B2p7ZdwIYZ166AxTGczxhPYrwDz2CP8xzq3DMcUpFg()
      );
   }

   public static void m$$Tgq0ztYyeblZflLJ3YaWeIMwrPk1UBnIby8sM7FmZY2AtMPwc74W8b6Ro3RM9cutkIX4QMvj2D1YGxAPmgZS3xx5olprJX105() {
      hXF9Wica9zBZra21yH7jvRILZV3NL1s1tn9k83EJ1cXMIssxQ12KyDEFnOA2kEduqS1D7d6n67KLulHSKFZhhzV5bniUilG1G.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
         fpUgGk3pCMSmT0cRNs5wjYfZ7LapbeoSAtFrNrO9WaVeW1tFU8MRizvpyTBQKKXVOln66WzHj93QB2KBOYFr0wxwsk1T1qV45.m$$IqA9eTODQODqKnmjp1YKvoX78844y2boIQ3dD0Wp2TL2PaXokZ9iQj6kvTyqOovHbiayK8l1XdEyAUcDGznvR7qZexHWtEmIA()
      );
      m$$qhfCqjzFIQILsfncqBUVE9H3iH2d53pzDvoIVgVUZ4nkJH6erOsOfu1fRawJOp51HU3FDgr44LRcaA9BDI4ctgQcPwZbLPgTB.m$$zPcIAFBcd6UcuqQvRCrqNzWJkbTDnGIFde1HeInyvQMygaChyIfFfSVrf7ynroMxuheKMmOFt6fJC7fVIZA3DCWtlDAcGJuqY();
      GL32C.glLineWidth(1.0F);
   }
}
