package me.mioclient;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import me.mioclient.m..HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import net.minecraft.util.InvalidIdentifierException;

enum m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5 {
   public static final long[] b;
   public static final Integer[] c;
   public static final Object[] f = new Object[43];
   public static final String[] g = new String[43];

   public m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5(
      String var3
   ) {
   }

   static {
      b();
      long var0 = 3587855080094893227L;
      long[] var6 = new long[2];
      int var3 = 0;
      String var4;
      int var5 = (var4 = (String).m$$wI1FuUGvpr916BouspCx3Ae56VSyObxUKyc3HolOC5fsCxIHCwJPDNSyd1hOYlXoSrinbvNmQmuAi2OpGq09cQDv9R0LYOE0E<"nFcgYtvGp4BrnnCn9QAP",1043700942>())
         .length();
      byte var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2)
            .getBytes(
               (String).m$$wI1FuUGvpr916BouspCx3Ae56VSyObxUKyc3HolOC5fsCxIHCwJPDNSyd1hOYlXoSrinbvNmQmuAi2OpGq09cQDv9R0LYOE0E<"gu8bAixHFw3o3qZ7VnHb",1186196880>()
            );
         var10001 = var3++;
         long var10004 = (
               (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L
            )
            ^ var0;
         byte var10003 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      b = var6;
      c = new Integer[2];
   }

   public static int e(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (g[var2] != null) {
         return var2;
      } else {
         Object var3 = f[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 51;
               case 1 -> 56;
               case 2 -> 45;
               case 3 -> 32;
               case 4 -> 18;
               case 5 -> 0;
               case 6 -> 59;
               case 7 -> 25;
               case 8 -> 52;
               case 9 -> 6;
               case 10 -> 12;
               case 11 -> 16;
               case 12 -> 23;
               case 13 -> 54;
               case 14 -> 22;
               case 15 -> 38;
               case 16 -> 41;
               case 17 -> 27;
               case 18 -> 58;
               case 19 -> 5;
               case 20 -> 53;
               case 21 -> 29;
               case 22 -> 14;
               case 23 -> 4;
               case 24 -> 37;
               case 25 -> 49;
               case 26 -> 42;
               case 27 -> 8;
               case 28 -> 11;
               case 29 -> 50;
               case 30 -> 1;
               case 31 -> 43;
               case 32 -> 44;
               case 33 -> 3;
               case 34 -> 15;
               case 35 -> 48;
               case 36 -> 24;
               case 37 -> 17;
               case 38 -> 20;
               case 39 -> 35;
               case 40 -> 34;
               case 41 -> 36;
               case 42 -> 63;
               case 43 -> 40;
               case 44 -> 55;
               case 45 -> 2;
               case 46 -> 31;
               case 47 -> 19;
               case 48 -> 28;
               case 49 -> 30;
               case 50 -> 10;
               case 51 -> 13;
               case 52 -> 21;
               case 53 -> 26;
               case 54 -> 60;
               case 55 -> 39;
               case 56 -> 9;
               case 57 -> 7;
               case 58 -> 61;
               case 59 -> 33;
               case 60 -> 62;
               case 61 -> 46;
               case 62 -> 57;
               default -> 47;
            };
            int[] var5 = new int[6];

            for (int var6 = 0; var6 < 6; var6++) {
               int var7 = 7 * (5 - var6);
               int var8 = (int)(var0 >>> var7 & 127L);
               var8 -= var4;
               if (var8 < 0) {
                  var8 += 128;
               }

               var5[var6] = var8;
            }

            char[] var10 = ((String)var3).toCharArray();

            for (int var11 = 0; var11 < var10.length; var11++) {
               int var13 = var5[var11 % var5.length];
               if (var13 == 0) {
                  break;
               }

               var10[var11] = (char)(var10[var11] ^ var13);
            }

            g[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static void b() {
      f[0] = "\u000f75\u0015cJ\u0011?/Z\u0004K\u0000$\"\u0000\"M";
      f[1] = boolean.class;
      g[1] = "java/lang/Boolean";
      f[2] = ":ECGd\\$MY\b\u0019L$";
      f[3] = "e?\u0002i#\u001be?\u00155/\u0014\u007ft\u0015+/\u0001x\u0005Asx";
      f[4] = "\u0000\u000b)\b\u0015p\u0000\u000b>T\u0019\u007f\u001a@>J\u0019j\u001d1o\u0015@";
      f[5] = "\u0004O\u0018<^\u0012\nF_4Y\tGG\u0012ud\u0014\u0018RR&\u0001M\rDN\u0019O2-\u0012C$@$\u0000r\u000e\u0001a6Q\u0013l)FKY\u001cO>X\u000e[~\u00049ZO\u0006\u0012b9v\u001e!^\u0000\u0002@,\u000bIcg\u0004\u0014\u0001\u0018f%\u0004+.\u0013t\u0006[E/ka\u001a\u000eK\n\u0019|iG\u001b\u0007ga\u0000@*X]L\u0010U";
      f[6] = double.class;
      g[6] = "java/lang/Double";
      f[7] = float.class;
      g[7] = "java/lang/Float";
      f[8] = void.class;
      g[8] = "java/lang/Void";
      f[9] = "GzGX\u001a]Is\u0000P\u001dF\u0004rM\u0011;k|K\u0010Y\u0000tAn3G>EHJZ\r@pbv:\u0003\u0007{nZ*p6p@(\u0013\u0007D\\I'=\r+\u0007Zu>\u0006\u0004|SP\u0000X\u0010kyL\fq\u0011a~w=\u0000\u0011xhU\u000fl\u0015_\u001d}\u0004b\u0011WYe&\u0000:\\E+\u001b]$}\u001cR\u000fT\u0018";
      f[10] = "(o8\u0015mz6g\"Z\u000bn1f\u001d\u00117";
      f[11] = "^o!E\u0014\u0003U`0\nu\r^k4P";
      f[12] = "]Q\u001ehn\u0006]Q\t4b\tG\u001a\t*b\u001c@kXr0";
      f[13] = "JD`LZ3JDw\u0010V<P\u000fw\u000eV)W~&T\u000fj";
      f[14] = "jB&AC,jB1\u001dO#p\t1\u0003O6wx`]\u001a}";
      f[15] = int.class;
      g[15] = "java/lang/Integer";
      f[16] = "\u0001O\u001dyz/\u0001O\n%v \u001b\u0004\n;v5\u001cu_d/";
      f[17] = "O\u0002OO\u0000\nO\u0002X\u0013\f\u0005UIX\r\f\u0010R8\tR^[";
      f[18] = "\u0000\u000eGWiO\u0000\u000eP\u000be@\u001aEP\u0015eU\u001d4\u0001J3\u0012";
      f[19] = "LY'B7NBP`J0U\u000fQ-\u000b\fTVQ^g\bshH\u007fW3l@xD\u00177Fs\nzk\u001c\u0013kzxg\u0010bNe<VooSo`\u007f\rry\u007fGi/\u0010[s{\u0016hymNsXmDlsdkn\u0012PTAFg\u0011[f`D\u000eMUjHI?cdFY]4RoRB\u0017l";
      f[20] = "3\u0011Mel_3\u0011Z9`P)ZZ'`E.+\u000bx4\u0006";
      f[21] = "pHqUL.~A6]K53@{\u001cLr|\u001c8sW\u000bLa\u0012vOtQ`\rTJ$gn\u0018M_yE\u0015\u0012Voy+f6LQwm`1Pw\u0017M_\u0010T\\\u000eld\u001a_D\u0012O\u001a1j\u0015;nxh`s\u0000E`=u@yo\u001akJd-Do8I\u0016(%O\u001bBn5[~\u001atN";
      f[22] = "\u0017DNAM\u0017\u0013RY(DA\u0002iHXX(@\u001eFM@S\tPO\u0013$";
      f[23] = "'<\u001d\u0014\u001d\u000e'lF\bs\tah]\u001e\u000f\u000fg\u0005I\u001c\u0018\u0001t:M\n\u000fh";
      f[24] = ")\u001d\u0010+Z!y\u0002\t*c+~\u0018\u0000|\u000f\u0019.TZ*cuz\u0006\u0003|\u001a4|\u001fX\u001b";
      f[25] = "\u001fi0-\n\rE.bjj\u0002\b: (\u001b\biFi\u000f\u001b(X-\f1\u00138\u001f&45\u000f\u0018\u0014J\u0019*\u0003\u001e\u001d\\?4-\u0016`_i7T7m|,\u0005+\u0000I]i\u0013P7\u0014i\u000fe\u000e\u000bJG)m\bYFi=o6\u0005^\u007fi\u0011:\n\u001bi\u000f\u0007.*i\u007f ,\u0011YB]j\u0005Z8\u0015XbUV\u0005Nt<)W^XqRi\b\rFx.hS\u001bC\u0016n7\u0000\u0005Jjol\u0016\u0000$*\"6U^\u0018t?j\u000bg\u0018f1jS[F{m4j^\u0015u71\u0011\u0017[|iUW\u0019K(-(\u0006\\\u001f}R";
      f[26] = "I`|(H:\u0019\u007fe)q0\u001eel\u007f\u001d\u0002H'0%LUOio'Hi\u0011t3yq";
      f[27] = "|H\u0001&V82\u0001\u001f 3`nU^$qW:H\u0002&uI\u001eA#(bi!A*-VZ+F\u0001vaT\"\u001c\u0006\u0000nz0\u000b8:\\[38\u0012\u000fqd\fG\u0003,C~84\u001d&^n!!9:cx= <%NZ$\u0000,6OO=\u001d'\bo@\u0000C84vh-F\u00124|_'F9J\bl \u001a\u00073Ij9A`u\ng!\u001fX3C}+y";
      f[28] = "~9=\u00036Rz/*j9\u0000`.VZd\u0006h)iT1\u000b(R";
      f[29] = "tGom\r\b$Xvl4\u0002#B\u007f:X0w\u000f\"f\u0004g~\\f!\t\u0019'\\&'4";
      f[30] = "mD5z$\"=[,{\u001d(:A%-q\u001am\u0006~s\"Mk_/(s1j\u00049-\u001d";
      f[31] = "UJ(EwhU\u001asY\u0019g\u0003\u001f\u0012\u0016\"e\u0017\b-\u0018whWs+\u0017zk\u000b\bbYs5o";
      f[32] = "\bC\foAF]O[l~\u001fTQ\u0007a\u0012-\u0003\u0013]>Bz\bT\u001av\u001dC\u0004\u0014\u0000a~";
      f[33] = "wZ1db)'E(e[# _!37\u0011w\u0018zmkFqA+65:p\u001a=3[";
      f[34] = "1\u000bL\u0006\u00118a\u0014U\u0007(2f\u000e\\QD\u00001N\f\f\u0018W2C_SL,{\rV\r(";
      f[35] = "\u001dUIRw\u0003S\u001cWT\u0012[\u000fHe\u0003]`r<\u0014@k[b\u001fVtQYs\u0015z}i\u0007j>\u0016bK~d?JR*\\S\u0005A\u0002\u007fZm\u0016xO|^\u0012'PZrz\u001e6\u0011o,ujYY\u0001NwDTDFLDL\u0007WuKeI5GpjCS/R{iU\u001a RTQ{\u001d\u000bS>{@A\u0019Z\u0005,R\\\u0006(\u0007#]F\u0000SNmT\u0018d";
      f[36] = "@\bw\u0010%'\u001b\u0005&_X~G\u001b/I4L\u001a\\u\u0016Xp\u001a\u0005(K3%U_#.iuA\u000ep\u0012<y\u0016\rO";
      f[37] = "\u0015]^\u00192\u001f@\u0012\u0004\u0012W\u0011\u0013\u0011\\\u0019;#B\\\u0002Egt\u0012WY\u001dh\u0010\u001f\u0015YFW\u001fN\u000f[\u001b<J\u0001UP~";
      f[38] = "0\u001dzL\u0011\u001dfMz\fa\u001dpQi\u0014:4\u0010\u0006e\u0017\rI2\u0005m2[3\u0006\u0012@3\u000e\u0012\u0010\u000632-%\u0017\u001dM*\u0011D!A:\u001f \b\u0001$z\u0019!6\u0016BzL<Dm/Z\n!\u0017 \u0013r)PB%\u001cs! '\u000e\u0001q\u0016\u0013D\u0005>_4\u000eG\u0004\r<5*4\u0007\u0018x\u0018\u0000(\u0002\u0003EsXI?\u0018g\b\u0011\u00076F\u0003";
      f[39] = "i|\t\u0004nK<3S\u000f\u000bEo0\u000b\u0004gw;tS\\: ow\u0017\\oFy%\u0017Y\u000bI|.\u0016\u00110\u001en3\tc`\u0010`+\u000e\b5_: k";
      f[40] = "liN(Z\u0001<vW)c\u000b;l^\u007f\u000f9m.\u0002%_nj`]'ZR4}\u0001yc";
      f[41] = "+\u0001eUR~{\u001e|Tkt|\u0004u\u0002\u0007F+C._R\u0011-\u001a\u007f\u0007\u0005m,Ai\u0002k";
      f[42] = "FVU/\u0010\u0001\u0019\u0018^o`\t\u0004J\u0012M\u0012/m\u00163v.,\u0019\u001b4F\u0002\fk#\u0005EP\u0015\u0013*\u0000F9\u0013o\u000b^}\u000f#KXQj-/j\u0019Tk;\u0017T\r\u001c,\u0005/f40E\u001b\u0011x\r\u0002.1\"z\u0001\u0002YY!I\\(M]<n\u000f4U\u0006<N8*V\u0000QI9\u001c.0\u0017\u0011\u001d\u0002\u0014\t\u0012J\u001b\u001c/^\u0000W\u0004n(\u0010\u000f\u0017_Rv\rSIf";
   }

   public static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 199 && var6 != 201 && var6 != 255 && var6 != 240) {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 250) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 234) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 199) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 201) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 255) {
               var7 = var0.findStaticGetter(var10, var16, var12);
            } else {
               var7 = var0.findStaticSetter(var10, var16, var12);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var7, var3.parameterCount() - 1, long.class);
      } catch (Exception var13) {
         StringBuilder var11 = new StringBuilder();
         var11.append(var13.getClass().getName())
            .append(" : ")
            .append(var8 != null ? var8.toString() : (var9 != null ? var9.toString() : " null "))
            .append(" : ")
            .append(var13.toString());
         throw new RuntimeException(var11.toString());
      }
   }

   public static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            "me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   public static Method h(long var0) {
      int var2 = e(var0);
      Object var3 = f[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = g[var2];
         int var5 = var4.indexOf(8);
         Class var6 = f(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         int var9 = -1;
         int var10 = var7;

         do {
            var9++;
            var10++;
         } while ((var10 = var4.indexOf(8, var10)) > -1);

         int var11;
         Class[] var12 = new Class[var11 = var9 - 1];
         Class var13 = null;
         var10 = var7 + 1;

         for (int var14 = 0; var14 < var9; var14++) {
            int var15 = var4.indexOf(8, var10);
            var13 = f(Long.parseLong(var4.substring(var10, var15), 36));
            if (var14 < var11) {
               var12[var14] = var13;
            }

            var10 = var15 + 1;
         }

         Class var21 = var6;

         while (true) {
            Method var24 = c(var21, var8, var13, var11, var12);
            if (var24 != null) {
               f[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = f(821939477707692L);
               break;
            }
         }

         var21 = var6;

         while (true) {
            Class[] var25;
            if ((var25 = var21.getInterfaces()) != null) {
               for (int var16 = 0; var16 < var25.length; var16++) {
                  Method var17 = d(var25[var16], var8, var13, var11, var12);
                  if (var17 != null) {
                     f[var2] = var17;
                     return var17;
                  }
               }
            }

            if (var21.getName().equals("java.lang.Object")) {
               StringBuffer var26 = new StringBuffer();
               var26.append("NoSuchMethodException in ").append(var6.getName()).append(' ').append(var13.getName()).append(' ').append(var8).append('(');
               int var27 = 0;

               while (var27 < var11) {
                  var26.append(var12[var27].getName());
                  if (++var27 < var11) {
                     var26.append(", ");
                  }
               }

               var26.append(')');
               throw new RuntimeException(var26.toString());
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = f(821939477707692L);
            }
         }
      }
   }

   public static Class f(long var0) {
      Class var3 = null;
      int var2 = e(var0);
      Object var4 = f[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(g[var2]);
            f[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   public static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   public static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25813;
      if (c[var3] == null) {
         c[var3] = (int)(b[var3] ^ var1);
      }

      return c[var3];
   }

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
   }

   public static Field g(long var0) {
      int var2 = e(var0);
      Object var3 = f[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = g[var2];
         int var5 = var4.indexOf(8);
         Class var6 = f(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = f(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = c(var10, var8, var9);
            if (var11 != null) {
               f[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = d(var12[var13], var8, var9);
                  if (var11 != null) {
                     f[var2] = var11;
                     return var11;
                  }
               }
            }

            if (var10.getName().equals("java.lang.Object")) {
               StringBuffer var17 = new StringBuffer();
               var17.append("NoSuchFieldException in ").append(var6.getName()).append(' ').append(var9.getName()).append(' ').append(var8);
               throw new RuntimeException(var17.toString());
            }

            var10 = var10.getSuperclass();
            if (var10 == null) {
               var10 = f(821939477707692L);
            }
         }
      }
   }

   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: ldc2_w 2687353913789600
      // 004: invokedynamic ú (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 009: ifne 156
      // 00c: aload 1
      // 00d: sipush 24246
      // 010: ldc2_w 7511950874430519906
      // 013: invokestatic me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5.a (IJ)I
      // 016: ldc2_w 2465347862305618
      // 019: invokedynamic ú (Ljava/lang/Object;IJ)Z bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e: ifne 156
      // 021: goto 028
      // 024: invokestatic me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 027: athrow
      // 028: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 02b: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 02e: ldc2_w 2447320104659862
      // 031: invokedynamic ú (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: ifne 156
      // 039: goto 040
      // 03c: invokestatic me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 03f: athrow
      // 040: sipush 4272
      // 043: ldc2_w 6184943135946568805
      // 046: invokestatic me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5.a (IJ)I
      // 049: ldc2_w 2992943683044614
      // 04c: invokedynamic ê (IJ)F bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: ldc_w 3.0
      // 054: fcmpl
      // 055: ifle 156
      // 058: goto 05f
      // 05b: invokestatic me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 05e: athrow
      // 05f: aload 1
      // 060: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 063: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 066: ldc2_w 1700126610426995
      // 069: invokedynamic ú (Ljava/lang/Object;J)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: ldc2_w 1911671661732503
      // 071: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/util/HashSet; bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: astore 2
      // 077: aload 2
      // 078: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 07b: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 07e: ldc2_w 2074038154715251
      // 081: invokedynamic ú (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: ldc2_w 2644572101003309
      // 089: invokedynamic ê (Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: ldc2_w 2226663701800771
      // 091: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: pop
      // 097: bipush 0
      // 098: istore 3
      // 099: iload 3
      // 09a: bipush 3
      // 09b: if_icmpgt 156
      // 09e: aload 2
      // 09f: ldc2_w 1654702303478377
      // 0a2: invokedynamic ú (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: astore 4
      // 0a9: aload 4
      // 0ab: ldc2_w 1614236212846515
      // 0ae: invokedynamic ú (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: ifeq 150
      // 0b6: aload 4
      // 0b8: ldc2_w 2030183838516891
      // 0bb: invokedynamic ú (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: checkcast net/minecraft/util/math/BlockPos
      // 0c3: astore 5
      // 0c5: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0c8: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 0cb: aload 5
      // 0cd: getstatic net/minecraft/util/math/Direction.field_11033 Lnet/minecraft/util/math/Direction;
      // 0d0: iload 3
      // 0d1: ldc2_w 2773174549340132
      // 0d4: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;IJ)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: ldc2_w 2548740916361267
      // 0dc: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/block/BlockState; bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: astore 6
      // 0e3: aload 6
      // 0e5: ldc2_w 2302426202211074
      // 0e8: invokedynamic ú (Ljava/lang/Object;J)Lnet/minecraft/block/Block; bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: getstatic net/minecraft/block/Blocks.field_10124 Lnet/minecraft/block/Block;
      // 0f0: if_acmpeq 14d
      // 0f3: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0f6: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0f9: ldc2_w 2176987080186468
      // 0fc: invokedynamic ú (Ljava/lang/Object;J)D bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 104: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 107: ldc2_w 2337918368115795
      // 10a: invokedynamic ú (Ljava/lang/Object;J)D bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: ldc2_w 1.0E-9
      // 112: dadd
      // 113: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 116: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 119: ldc2_w 2947614913573402
      // 11c: invokedynamic ú (Ljava/lang/Object;J)D bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 124: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 127: ldc2_w 2849638221234815
      // 12a: invokedynamic ú (Ljava/lang/Object;J)F bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 132: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 135: ldc2_w 1884101345925140
      // 138: invokedynamic ú (Ljava/lang/Object;J)F bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: bipush 0
      // 13e: ldc2_w 1766071740546698
      // 141: invokedynamic ê (DDDFFZJ)V bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: goto 14d
      // 149: invokestatic me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$5.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 14c: athrow
      // 14d: goto 0a9
      // 150: iinc 3 1
      // 153: goto 099
      // 156: return
   }

   public static String m$$wI1FuUGvpr916BouspCx3Ae56VSyObxUKyc3HolOC5fsCxIHCwJPDNSyd1hOYlXoSrinbvNmQmuAi2OpGq09cQDv9R0LYOE0E(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{80, -82, 85, 95, -115, -31, 41, -25, 31, 60, 81};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 11];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
