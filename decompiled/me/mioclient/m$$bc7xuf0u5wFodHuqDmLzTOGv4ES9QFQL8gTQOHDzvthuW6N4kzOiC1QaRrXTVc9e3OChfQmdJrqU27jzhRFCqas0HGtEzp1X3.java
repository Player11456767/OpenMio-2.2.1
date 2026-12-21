package me.mioclient;

import com.google.gson.JsonObject;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.util.InvalidIdentifierException;

public class m$$bc7xuf0u5wFodHuqDmLzTOGv4ES9QFQL8gTQOHDzvthuW6N4kzOiC1QaRrXTVc9e3OChfQmdJrqU27jzhRFCqas0HGtEzp1X3 {
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final Object[] a = new Object[19];
   public static final String[] b = new String[19];

   static {
      a();
      long var6 = 7044487631685433905L;
      long var10002 = 6725081762969212775L ^ var6;
      byte var10001 = -1;
      long var4 = var10002;
      āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = (int)var4;
      long var2 = 4325208906502579109L;
      var10002 = 3543826868005910077L ^ var2;
      var10001 = -1;
      long var0 = var10002;
      āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"û">(
         var0, 989775181220304L
      );
   }

   public static Class b(long var0) {
      Class var3 = null;
      int var2 = a(var0);
      Object var4 = a[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(b[var2]);
            a[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   public static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = b(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   public static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = b(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   public static Field c(long var0) {
      int var2 = a(var0);
      Object var3 = a[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = b[var2];
         int var5 = var4.indexOf(8);
         Class var6 = b(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = b(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = a(var10, var8, var9);
            if (var11 != null) {
               a[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = b(var12[var13], var8, var9);
                  if (var11 != null) {
                     a[var2] = var11;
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
               var10 = b(564019324271864L);
            }
         }
      }
   }

   public static Method d(long var0) {
      int var2 = a(var0);
      Object var3 = a[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = b[var2];
         int var5 = var4.indexOf(8);
         Class var6 = b(Long.parseLong(var4.substring(0, var5), 36));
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
            var13 = b(Long.parseLong(var4.substring(var10, var15), 36));
            if (var14 < var11) {
               var12[var14] = var13;
            }

            var10 = var15 + 1;
         }

         Class var21 = var6;

         while (true) {
            Method var24 = a(var21, var8, var13, var11, var12);
            if (var24 != null) {
               a[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = b(564019324271864L);
               break;
            }
         }

         var21 = var6;

         while (true) {
            Class[] var25;
            if ((var25 = var21.getInterfaces()) != null) {
               for (int var16 = 0; var16 < var25.length; var16++) {
                  Method var17 = b(var25[var16], var8, var13, var11, var12);
                  if (var17 != null) {
                     a[var2] = var17;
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
               var21 = b(564019324271864L);
            }
         }
      }
   }

   public static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            "me/mioclient/m$$bc7xuf0u5wFodHuqDmLzTOGv4ES9QFQL8gTQOHDzvthuW6N4kzOiC1QaRrXTVc9e3OChfQmdJrqU27jzhRFCqas0HGtEzp1X3"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   public static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 228 && var6 != 'V' && var6 != 'R' && var6 != 186) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 234) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 251) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 228) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'V') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'R') {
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

   public static void a() {
      a[0] = "\u001fy<ysl\u0013q=2:d\u000fy?y^p\u0013x\u001e5~f\u001fb";
      a[1] = "d7O[}\u0016o8^\u0014\u0000\u000e|?W]";
      a[2] = boolean.class;
      b[2] = "java/lang/Boolean";
      a[3] = ".7 O,+ >gG+0m?*\u0006$\u0015\u0016 `j\"\u0015w\u0002;O\u0010*+:WE26\u0006 Kx\f2\u000bkJn,\u0013s\u0000|w,w5\u00198X#\u0012p\u0018^\u0010\u0007!w\u0001>x\r\u0002,\u0005=g.\b\u0016\u001bjE\u0004\u0005\u0011'~\u0014\u0012,*\u001c\u007fQ\u0017\u000b\"`lV(\u0010&jvSq5+f\u007fj(";
      a[4] = long.class;
      b[4] = "java/lang/Long";
      a[5] = int.class;
      b[5] = "java/lang/Integer";
      a[6] = "k\u0016)\u001c:/u\u001e3S].d\u0005>\t{(";
      a[7] = "\u0016\u0016c\u0002+.\b\u001eyMV>\b";
      a[8] = "|g$6^\u0003wh5y?\r|c1#";
      a[9] = "F,\u0006@'\u0016H%AH \r\u0005$\f\t,\u001a\u001c1]K~\f\u001e>nB*1^8l@\u0002\u0003\u007f\u0006o[z<xpyk\u001f5\u0013.||\u00011o3^Y&\f|\u007ff\u0019%\u0003d k\u001c\u001f\u0018y;py\u0018\u001a\u0012,\u001bb\r\u0011M\u0018EI\u0004\u000bZ\u001c\u001a\u001a$\u0003C\u001bnn?\u0018Xy`j:<Q9\u0019u}";
      a[10] = "\u0007{K/zX\u0019sQ`\u0019L\u001d>x  _\u0014";
      a[11] = "hen\u0011\u001b\u0011+lo\u0001$Ez'p\u0016UO\u001b[91Uo*0\\\u000f]\u007fm;d\u000bA_fWI\u0014MYoAo\ncQ\u0012B9\t\u001ap\u001fa|;eG;@9-\u001epft_[@L8ZySF\u001e4tmQxB,b9/tMit_9`m\u001bbp\u0012_\u001e0@:;\u0014\u007fgE2kJX?wn\nZNj\u000b;\u0017O_32p\u000e@\u0018V";
      a[12] = "O@C`5\u0007\u0003WNoN\u0004\u001aGa|>\u0018s\u0005[z1\u0001JNBuvd";
      a[13] = "7l\u001a-i\u000br.N}\u0004\u0015v;\f~x\u0013pVJk`\u0005q5\u0006|m\n\n";
      a[14] = "J~W#m!\u0016$\f*\r\u0014AhZ1582x+}G{7~\u0018<kw\u0013r \u000eK#\nW*zw\r\te\u000f\u0004j\u00140!\u000fynu\u001aDQz0\u000e\u000bv\u0016\u0000I&Or\u0007\"T\u0018\u0010y5\u0002<-1r-|\u007f3@r!;_\t6u #\\\u0001,KS'i\r\"d&2wr\u0012\"8@6z\u0019\"\u0010=t6\u0000ej{p#\u000e`\u00109w.J\u0019";
      a[15] = "h\"\u0006T\u000b;x4S(\n<z \u001es\n&\u0006gUD]7y\"\u0017\u0010\rZ";
      a[16] = "\u001b>(\u001ba\u0001Bv/\u000e\u0001\u001cIz\u0016\re\u000eI\u0006u\u0006q\u001e[ht\u000bzC$";
      a[17] = "eY{;\\UuO.GP]p!+-YU7^\u007f\"\r\u000e\u000b\u0018n,OQ2Sw#\b4";
      a[18] = "'@G2}#kWJ=\u0006&vL_C;\"kQ\\-:/`\f#";
   }

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static int a(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (b[var2] != null) {
         return var2;
      } else {
         Object var3 = a[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 9;
               case 1 -> 47;
               case 2 -> 17;
               case 3 -> 23;
               case 4 -> 11;
               case 5 -> 12;
               case 6 -> 33;
               case 7 -> 54;
               case 8 -> 58;
               case 9 -> 6;
               case 10 -> 13;
               case 11 -> 60;
               case 12 -> 15;
               case 13 -> 50;
               case 14 -> 34;
               case 15 -> 31;
               case 16 -> 44;
               case 17 -> 25;
               case 18 -> 2;
               case 19 -> 36;
               case 20 -> 10;
               case 21 -> 30;
               case 22 -> 48;
               case 23 -> 27;
               case 24 -> 53;
               case 25 -> 8;
               case 26 -> 52;
               case 27 -> 43;
               case 28 -> 59;
               case 29 -> 51;
               case 30 -> 28;
               case 31 -> 38;
               case 32 -> 1;
               case 33 -> 14;
               case 34 -> 21;
               case 35 -> 4;
               case 36 -> 40;
               case 37 -> 39;
               case 38 -> 22;
               case 39 -> 5;
               case 40 -> 18;
               case 41 -> 46;
               case 42 -> 3;
               case 43 -> 49;
               case 44 -> 7;
               case 45 -> 55;
               case 46 -> 63;
               case 47 -> 45;
               case 48 -> 37;
               case 49 -> 61;
               case 50 -> 62;
               case 51 -> 57;
               case 52 -> 0;
               case 53 -> 24;
               case 54 -> 42;
               case 55 -> 32;
               case 56 -> 56;
               case 57 -> 26;
               case 58 -> 16;
               case 59 -> 29;
               case 60 -> 20;
               case 61 -> 19;
               case 62 -> 41;
               default -> 35;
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

            b[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
   }

   public static boolean m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(JsonObject param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ldc2_w 1073626613299154
      // 04: invokedynamic ê (Ljava/lang/Object;J)Ljava/util/Set; bsm=me/mioclient/m$$bc7xuf0u5wFodHuqDmLzTOGv4ES9QFQL8gTQOHDzvthuW6N4kzOiC1QaRrXTVc9e3OChfQmdJrqU27jzhRFCqas0HGtEzp1X3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09: ldc2_w 982139911887138
      // 0c: invokedynamic ê (Ljava/lang/Object;J)Ljava/util/Iterator; bsm=me/mioclient/m$$bc7xuf0u5wFodHuqDmLzTOGv4ES9QFQL8gTQOHDzvthuW6N4kzOiC1QaRrXTVc9e3OChfQmdJrqU27jzhRFCqas0HGtEzp1X3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 1
      // 12: aload 1
      // 13: ldc2_w 876923550170658
      // 16: invokedynamic ê (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$bc7xuf0u5wFodHuqDmLzTOGv4ES9QFQL8gTQOHDzvthuW6N4kzOiC1QaRrXTVc9e3OChfQmdJrqU27jzhRFCqas0HGtEzp1X3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: ifeq 61
      // 1e: aload 1
      // 1f: ldc2_w 1267338910566345
      // 22: invokedynamic ê (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$bc7xuf0u5wFodHuqDmLzTOGv4ES9QFQL8gTQOHDzvthuW6N4kzOiC1QaRrXTVc9e3OChfQmdJrqU27jzhRFCqas0HGtEzp1X3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: checkcast java/util/Map$Entry
      // 2a: astore 2
      // 2b: aload 2
      // 2c: ldc2_w 1149821425420935
      // 2f: invokedynamic ê (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$bc7xuf0u5wFodHuqDmLzTOGv4ES9QFQL8gTQOHDzvthuW6N4kzOiC1QaRrXTVc9e3OChfQmdJrqU27jzhRFCqas0HGtEzp1X3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: instanceof com/google/gson/JsonObject
      // 37: ifeq 58
      // 3a: aload 2
      // 3b: ldc2_w 1149821425420935
      // 3e: invokedynamic ê (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$bc7xuf0u5wFodHuqDmLzTOGv4ES9QFQL8gTQOHDzvthuW6N4kzOiC1QaRrXTVc9e3OChfQmdJrqU27jzhRFCqas0HGtEzp1X3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: checkcast com/google/gson/JsonObject
      // 46: ldc2_w 800731531799378
      // 49: invokedynamic û (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$bc7xuf0u5wFodHuqDmLzTOGv4ES9QFQL8gTQOHDzvthuW6N4kzOiC1QaRrXTVc9e3OChfQmdJrqU27jzhRFCqas0HGtEzp1X3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: ifne 5e
      // 51: goto 58
      // 54: invokestatic me/mioclient/m$$bc7xuf0u5wFodHuqDmLzTOGv4ES9QFQL8gTQOHDzvthuW6N4kzOiC1QaRrXTVc9e3OChfQmdJrqU27jzhRFCqas0HGtEzp1X3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 57: athrow
      // 58: bipush 0
      // 59: ireturn
      // 5a: invokestatic me/mioclient/m$$bc7xuf0u5wFodHuqDmLzTOGv4ES9QFQL8gTQOHDzvthuW6N4kzOiC1QaRrXTVc9e3OChfQmdJrqU27jzhRFCqas0HGtEzp1X3.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 5d: athrow
      // 5e: goto 12
      // 61: bipush 1
      // 62: ireturn
   }

   public static boolean m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(JsonObject var0, String... var1) {
      for (String var5 : var1) {
         try {
            if (!a<"ê">(var0, var5, 1224433324782700L)) {
               return false;
            }
         } catch (InvalidIdentifierException var6) {
            throw a(var6);
         }
      }

      return true;
   }
}
