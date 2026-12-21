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

enum m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4 {
   public static final long[] b;
   public static final Integer[] c;
   public static final Object[] f = new Object[49];
   public static final String[] g = new String[49];

   public m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4(
      String var3
   ) {
   }

   static {
      b();
      long var0 = 8882619675490678667L;
      long[] var6 = new long[3];
      int var3 = 0;
      String var4;
      int var5 = (var4 = (String).m$$aO7JCB7VvXhcvfWBnjo9yaDr2QR6JcXQBzPp2nEjtHU51ryivN5dyoorEebb9hOiUv3RzywtMA2UUeY49mnwuz3DcJ0HhBrgv<"xBZDRWq77uJfa7GogL99",984352073>())
         .length();
      byte var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2)
            .getBytes(
               (String).m$$aO7JCB7VvXhcvfWBnjo9yaDr2QR6JcXQBzPp2nEjtHU51ryivN5dyoorEebb9hOiUv3RzywtMA2UUeY49mnwuz3DcJ0HhBrgv<"OK5bLKUy1rJm7prFnB6u",331876239>()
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
      c = new Integer[3];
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
               case 0 -> 12;
               case 1 -> 9;
               case 2 -> 20;
               case 3 -> 62;
               case 4 -> 38;
               case 5 -> 5;
               case 6 -> 28;
               case 7 -> 32;
               case 8 -> 54;
               case 9 -> 15;
               case 10 -> 46;
               case 11 -> 22;
               case 12 -> 18;
               case 13 -> 19;
               case 14 -> 27;
               case 15 -> 63;
               case 16 -> 1;
               case 17 -> 6;
               case 18 -> 25;
               case 19 -> 26;
               case 20 -> 58;
               case 21 -> 36;
               case 22 -> 59;
               case 23 -> 16;
               case 24 -> 24;
               case 25 -> 61;
               case 26 -> 40;
               case 27 -> 41;
               case 28 -> 7;
               case 29 -> 60;
               case 30 -> 50;
               case 31 -> 45;
               case 32 -> 11;
               case 33 -> 37;
               case 34 -> 52;
               case 35 -> 14;
               case 36 -> 33;
               case 37 -> 10;
               case 38 -> 30;
               case 39 -> 23;
               case 40 -> 39;
               case 41 -> 2;
               case 42 -> 8;
               case 43 -> 48;
               case 44 -> 47;
               case 45 -> 0;
               case 46 -> 35;
               case 47 -> 13;
               case 48 -> 17;
               case 49 -> 56;
               case 50 -> 31;
               case 51 -> 29;
               case 52 -> 44;
               case 53 -> 43;
               case 54 -> 4;
               case 55 -> 57;
               case 56 -> 53;
               case 57 -> 49;
               case 58 -> 55;
               case 59 -> 3;
               case 60 -> 21;
               case 61 -> 42;
               case 62 -> 51;
               default -> 34;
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
      f[0] = "\u0007D\u001bg\u0016o\u0019L\u0001(qn\bW\frWh";
      f[1] = boolean.class;
      g[1] = "java/lang/Boolean";
      f[2] = "(bs\u0000m_6jiO\u0010O6";
      f[3] = "H\u0007KXtKH\u0007\\\u0004xDRL\\\u001axQU=\bB/";
      f[4] = "\u0007:`/E=\u0007:wsI2\u001dqwmI'\u001a\u0000&2\u0010";
      f[5] = float.class;
      g[5] = "java/lang/Float";
      f[6] = void.class;
      g[6] = "java/lang/Void";
      f[7] = ":\u0016;3'\u0019:\u0016,o+\u0016 ],q+\u0003',~*sI";
      f[8] = "\u000eC\u0006O?d\u000eC\u0011\u00133k\u0014\b\u0011\r3~\u0013yCVk?";
      f[9] = "A\u0016Hr\u0014NO\u001f\u000fz\u0013U\u0002\u001eB;5xz'\u001fs\u000egG\u0002<m0VN&U'Ncd\u001a5)\thh6%Z8cFD\u001c-JOOK2'%\u0014\\\u00191,\noU<\u000fr\u001ex\u007f \u0003[\u001frx\u001b2*\u001fkn9\u0000F\u001bL\u001b\u0011\u000bH\u001fD_\t)*4OCG\u0014w*n\u001a>\u0000~\u0016";
      f[10] = "8&7OXa&.-\u0000>u!/\u0012K\u0002";
      f[11] = "1\n~2nw:\u0005o}\u000fy1\u000ek'";
      f[12] = "lJdcS_lJs?_Pv\u0001s!_Eqp\"y\r";
      f[13] = "lp:\u001cz\u0010by}\u0014}\u000b/x0U{5d\u007f]8jL1~-\u0015e6pw`\u0004AGpmg!K2L-%\u000bA\u00164EUGC=O$B8!\u000bY\"-D+\u0010P\u007fp&X\u0019JOf\t{<MQu +\u0015N,D\u0013G\fEML3&8r_s\u0005_\u00133r_\u0013Q<osc=U";
      f[14] = int.class;
      g[14] = "java/lang/Integer";
      f[15] = "5]\u0013P\u000eS5]\u0004\f\u0002\\/\u0016\u0004\u0012\u0002I(gUH[\n";
      f[16] = "\u001b1\nb?`\u001b1\u001d>3o\u0001z\u001d 3z\u0006\u000bL~f1";
      f[17] = "M#\u0000GA`F,\u0011\b)`H#\u0002";
      f[18] = ">:wyW\u001b030qP\u0000}2}0S\u00139h5[y\u001e11\t\u007fY1\u001e>;U[\u0018\u001b+\b\\V\u0018\u001d\f\u0012y\n\u0006\u0011h<dn\u001b45\u001frS\u001c0\u001b\ne\u000b0<7oBmMk\u001b7G\u0006\u001e$\u000b,#XEjn\u001d{w@&i+pV\u0007 '(lj\u0012&\u001d\u0017ef\r\u001a<0R\u000b";
      f[19] = "ux\u0019\u0002o\u001bux\u000e^c\u0014o3\u000e@c\u0001hB[\u001f:";
      f[20] = "\u0016Z[bn\u0013\u0016ZL>b\u001c\f\u0011L b\t\u000b`\u001d\u007f0B";
      f[21] = "\"(X\u0019\u0003\u001a\"(OE\u000f\u00158cO[\u000f\u0000?\u0012\u001e\u0004YG";
      f[22] = "6p\u0017\rrr6p\u0000Q~},;\u0000O~h+JU\u0010)";
      f[23] = "=T\b:i3=T\u001ffe<'\u001f\u001fxe) nM\"1m";
      f[24] = "|7RM\u0002\\|7E\u0011\u000eSf|E\u000f\u000eFa\r\u0017QY\r";
      f[25] = "}\u0002L=!'}\u0002[a-(gI[\u007f-=`8\t!zw";
      f[26] = "|X2F`\r|X%\u001al\u0002f\u0013%\u0004l\u0017abt[8T";
      f[27] = "\u001d] H\u000b\u001e\u0013Tg@\f\u0005^U*\u0001\u000bB\u0011\tin\u0010;!tCk\bD<u\\I\r\u0014\n{IP\u0018I(\u0000CK(IFsgQ\u0016G\u0000u`M0' JAI\u001b>\u0001qKB\u0003\"\"\u000f`wR\u000b\u0003m9}40(ulh\u0007I\u0002\u000f:W#\u001d)ziTQ\u0018HZJ_)\u00056kKi\t";
      f[28] = "5n8\u0015q9j5;i--u\u0010m\u00191D|={\u0003/<l4{i";
      f[29] = "aAixd\u00011Et%[\f$M|-'\n\" =|c\u0011d]b'`m";
      f[30] = "\u000fg\b\u0003}>P&\u0015\u0001\u00118X&\n\u000f}\n\bjPY\u0011gIe\b\u0015s#\u0004b\u0005h";
      f[31] = "A\u0015V>E_\u001eTK<)Y\u0016TT2Ek@\u0016\bh\u0016<G\u0015^eH@\u0005QV0)\u0000\u001fS\u000f-\u0016X\u001b\u0010IU";
      f[32] = "Q\u0018\u0000\u0007nQ\u000b\u0018\u0018\u0003\u0004S\u0001_\u0011_haS\u0012I\t\u0004\u000b\u000b\u0018K_cN\u0002@\u00018";
      f[33] = "{H\u001a<c\u000e=Z\ny\u0012Qi\nViPf=\u0017\nkTx\u0019\u001e+eCX&\u001e\"`wk,\u0019\t;@e%C\u000eMOK7T0w}j4g\u001aBPU\u000b\u0018\u000babO?k\u0015k\u007f_&~1wBI:\u007f4hok#_${n~:B/ENq\u0007\u001c0yWY*\u0019\u001ay]n \u00191\u0007(HzD\u0015el\u0005}Ih8/\u000e7H\u0016f#U9&";
      f[34] = "=-\u007f\u000b}\u0005bv|w'\u0015viGH3A}w)I!\u00056\u0015";
      f[35] = "C:r\u0012w\u0006\u001c{o\u0010\u001b\u0000\u0014{p\u001ew2@6-B+eIhk\u0016{\u0018\u0018cz\u001e\u001b";
      f[36] = "]\u0018+\u001a$0U\u001di\u0013Ok@Q\r-\u0012~\"\u001167,\u007f7\u0012\u0018VrU1\u0018c\"2CPF\u001c\b(_\u0000\u00014&#P',\u0001[5\\3 \u0001.&3)\u001ch\u000e$U+\u0001,S&PP\r3&?u-\u0019\"9!c\t,\u0012\f?`\u0000\u0016o\u0017 n.\u0002\u0012,\"1)0\rU\t`02\fkriWG4\f7`\u000f\rSZ1q\u0001\u0000)\u0012sq\n}b\u00150c\u0011\u0007*W0hl";
      f[37] = "WD<!+r\u0007@!|\u0014w\u0002IS\"f'\u0015G=#tc^%!vot\f]1\u007fo\u001e";
      f[38] = "\u0011WgMwt\u0014Wj\u0001Is\u0015Eg\u0014%AB\u0007=Ku\u0016\u0012\u0002;\u001a6l\u001c\u0007g\u0013I";
      f[39] = "\u00192zb8u\u0015?$lGp\u0017%ry\u0019w\u0017?v\u0005{#\u0019rzy9g\u0011'\u001b";
      f[40] = "3xY>e}f{_5X.5az-<<5\u001d\u001b6a::s\u001a$%qX";
      f[41] = ")i\u0016Sir)j\u001fY\u0003n(n\u000eRo\\u)T\r\u0003f*b\u0015\u0004o`*\u007f\u00125je%,PWoe(`n";
      f[42] = "@op\b?YFom\u000f\u000eP@|`\u0014bb\u00111>H>5C0g\u000bh\u000b]gz\u0010\u000eXBp{Bb^Bm|s";
      f[43] = "\u000e61Z\u0004M^#`W`B\r3iR\fpZ~0\u0004`H\f!c\fXB^$05\u000fV^/cYQ[\u00193\tU\u000f[\f(nP\f\u001f\u0007O";
      f[44] = "\fX*{6\u000e\nX7|\u0007\u0007\fK:gk5X\u000fb?6b\u0000Sbq9\u001e\u001cQ6\u007f\u0007S\u001fH7}}\u001b]H<\u0000j\r\u0011Lkll\r\fKZ";
      f[45] = "+3'Kkztr:I\u0007||r%GkN/6z\u0011\u0007$*\u007fzJ`~*g~ ";
      f[46] = "uJ}\t\u0001U}O?\u0000j\u000eh\u0003=\u0013 &\u001clA!T\u0002.\u0014hC5\u0006\u0019A\\\u0002\u0017\"!k\\\u001eQ\u0017\u0002~f7\u0011\u0002!nZ#,\f$d5F\u0015\u0011\u0007RU\u0012\u001b\u000f5At(VQ\nLX&\u0010\u0013\u0002a:'\u001b\u00118\u0012W\u0007(\u0010\r\u00108\u0015RW\u001fAh\t\u000f1%\u0012u\u0012\u0017[+EDx[\u0015;Bx\u0002\u0013W;I\u0005I\u0014\u0014)R\u007f\u0001V\u0014\"/9\u001c\u0011P<\u0010a\u0018R\u0016D";
      f[47] = "S\u000fa9P\u001f\fN|;<\u0019\u0004Nc5P+W\u000b;n<\u0013\u0018\fc8PM\u0015K\u007fR\u0000\u0018\u0012\t{mX\u001cQO\u0003";
      f[48] = "\\-P\u0015G?V2_B*:\u0011qItX\u001cx-hOd\u001f\f o\u007fH?~\u0018^|\u001a&\u0006\u0011[\u007fs z0\u0005DE\u0010^c\nSg\u001c\u007f\"\u000fRq$A6G\u0015O\u001cs\u000fk|Q\"m6Y\u0017{\u0011o:Y`\u0013\u0012\\gst\u0017\u000f{4olL\u000f[\u0003qoJb\\\u0002G\u0017z$\u0004&Y-\u001b!B0HWScB;5\u0011\u00175\r<ISS=X]";
   }

   public static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 204 && var6 != 'F' && var6 != 221 && var6 != 241) {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'H') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'I') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 204) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'F') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 221) {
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
            "me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4"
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
               var21 = f(809799031864016L);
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
               var21 = f(809799031864016L);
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 30513;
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
               var10 = f(809799031864016L);
            }
         }
      }
   }

   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: sipush 8471
      // 003: ldc2_w 3991310738450241063
      // 006: invokestatic me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.a (IJ)I
      // 009: ldc2_w 3447661778251926
      // 00c: invokedynamic I (IJ)F bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: ldc_w 3.0
      // 014: fcmpl
      // 015: ifle 196
      // 018: aload 1
      // 019: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 01c: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 01f: ldc2_w 2118859584790394
      // 022: invokedynamic H (Ljava/lang/Object;J)Lnet/minecraft/util/math/Box; bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: ldc2_w 2348859958405879
      // 02a: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;J)Ljava/util/HashSet; bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: astore 2
      // 030: aload 2
      // 031: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 034: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 037: ldc2_w 2499414504088610
      // 03a: invokedynamic H (Ljava/lang/Object;J)Lnet/minecraft/util/math/Vec3d; bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: ldc2_w 2984187917652571
      // 042: invokedynamic I (Ljava/lang/Object;J)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: ldc2_w 2622362926443344
      // 04a: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: pop
      // 050: bipush 0
      // 051: istore 3
      // 052: iload 3
      // 053: i2f
      // 054: aload 1
      // 055: getfield me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak.m$$vBtu5PqLFBLtHXPFHe30xHsizBMI7ipyvMlV5aKHbAaRNpxdhV82HV0Tgzgr934vuYCa932bsBYq2lqPL0dYj5B5CLAemXU56 Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 058: ldc2_w 2875336856957404
      // 05b: invokedynamic H (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: checkcast java/lang/Float
      // 063: ldc2_w 2750532111385550
      // 066: invokedynamic H (Ljava/lang/Object;J)F bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: fcmpg
      // 06c: ifgt 196
      // 06f: aload 2
      // 070: ldc2_w 2079468627244541
      // 073: invokedynamic H (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: astore 4
      // 07a: aload 4
      // 07c: ldc2_w 2019696624659938
      // 07f: invokedynamic H (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: ifeq 190
      // 087: aload 4
      // 089: ldc2_w 2459447180077949
      // 08c: invokedynamic H (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: checkcast net/minecraft/util/math/BlockPos
      // 094: astore 5
      // 096: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 099: getfield net/minecraft/client/MinecraftClient.field_1687 Lnet/minecraft/client/world/ClientWorld;
      // 09c: aload 5
      // 09e: getstatic net/minecraft/util/math/Direction.field_11033 Lnet/minecraft/util/math/Direction;
      // 0a1: iload 3
      // 0a2: ldc2_w 3109338298651134
      // 0a5: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;IJ)Lnet/minecraft/util/math/BlockPos; bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: ldc2_w 2901865663943325
      // 0ad: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/block/BlockState; bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: astore 6
      // 0b4: aload 6
      // 0b6: ldc2_w 2691552717727660
      // 0b9: invokedynamic H (Ljava/lang/Object;J)Lnet/minecraft/block/Block; bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: getstatic net/minecraft/block/Blocks.field_10124 Lnet/minecraft/block/Block;
      // 0c1: if_acmpeq 18d
      // 0c4: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 0c7: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0ca: ldc2_w 3234983314808382
      // 0cd: invokedynamic H (Ljava/lang/Object;J)Lnet/minecraft/item/ItemStack; bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: ldc2_w 2296422728179052
      // 0d5: invokedynamic H (Ljava/lang/Object;J)Lnet/minecraft/item/Item; bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: getstatic net/minecraft/item/Items.field_8705 Lnet/minecraft/item/Item;
      // 0dd: if_acmpne 0ef
      // 0e0: goto 0e7
      // 0e3: invokestatic me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0e6: athrow
      // 0e7: bipush 1
      // 0e8: goto 0f0
      // 0eb: invokestatic me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 0ee: athrow
      // 0ef: bipush 0
      // 0f0: istore 7
      // 0f2: getstatic net/minecraft/item/Items.field_8705 Lnet/minecraft/item/Item;
      // 0f5: sipush 12270
      // 0f8: ldc2_w 4444756154223122653
      // 0fb: invokestatic me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.a (IJ)I
      // 0fe: ldc2_w 2537123567364498
      // 101: invokedynamic I (Ljava/lang/Object;IJ)I bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: istore 8
      // 108: iload 8
      // 10a: bipush -1
      // 10b: if_icmpne 11a
      // 10e: iload 7
      // 110: ifeq 18d
      // 113: goto 11a
      // 116: invokestatic me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 119: athrow
      // 11a: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 11d: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 120: getstatic me/mioclient/m$$npo9ZIOxvhCAIq7Gt2An5ScxwuD2xBWuUMLn0fD1Z1CIwIXLoTanEyY5tbqpFWOVjaPzcMwsrDsn0WYD0ceUnm2aHHF3B3nUO.m$$HFQ0smLtvSwyGa2hEBvL56Zxp3uWwg9lJFUFylnrLaTmeDVV8C8aBUZHkL3c28grvcpZ2XWoyZDjwyAY9lxTLrHl81jQivuhn I
      // 123: i2f
      // 124: ldc2_w 2239622184822238
      // 127: invokedynamic H (Ljava/lang/Object;FJ)V bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: iload 7
      // 12e: ifne 152
      // 131: goto 138
      // 134: invokestatic me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 137: athrow
      // 138: iload 8
      // 13a: sipush 20856
      // 13d: ldc2_w 5370946895941838409
      // 140: invokestatic me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.a (IJ)I
      // 143: ldc2_w 3279235749556837
      // 146: invokedynamic I (IIJ)V bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: goto 152
      // 14e: invokestatic me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 151: athrow
      // 152: iload 7
      // 154: ifeq 161
      // 157: getstatic net/minecraft/util/Hand.field_5810 Lnet/minecraft/util/Hand;
      // 15a: goto 164
      // 15d: invokestatic me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 160: athrow
      // 161: getstatic net/minecraft/util/Hand.field_5808 Lnet/minecraft/util/Hand;
      // 164: astore 9
      // 166: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 169: getfield net/minecraft/client/MinecraftClient.field_1761 Lnet/minecraft/client/network/ClientPlayerInteractionManager;
      // 16c: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 16f: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 172: aload 9
      // 174: ldc2_w 3034920059864014
      // 177: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Lnet/minecraft/util/ActionResult; bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: pop
      // 17d: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge Lnet/minecraft/client/MinecraftClient;
      // 180: getfield net/minecraft/client/MinecraftClient.field_1724 Lnet/minecraft/client/network/ClientPlayerEntity;
      // 183: aload 9
      // 185: ldc2_w 3339041668134573
      // 188: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;J)V bsm=me/mioclient/m$$HYVTylsFkqZrMwbU383BHiS6tIDECEEBj7z27nc8T8X5pjW3wNyOimcYSSeDbSThT5bJBJfYfm7bmWbeszO5Ino4rhWO6Mfak$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: goto 07a
      // 190: iinc 3 1
      // 193: goto 052
      // 196: return
   }

   public static String m$$aO7JCB7VvXhcvfWBnjo9yaDr2QR6JcXQBzPp2nEjtHU51ryivN5dyoorEebb9hOiUv3RzywtMA2UUeY49mnwuz3DcJ0HhBrgv(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{8, 106, -38, -127, 121, 46, 13, -112, -21, -62, 26, 68};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 12];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
