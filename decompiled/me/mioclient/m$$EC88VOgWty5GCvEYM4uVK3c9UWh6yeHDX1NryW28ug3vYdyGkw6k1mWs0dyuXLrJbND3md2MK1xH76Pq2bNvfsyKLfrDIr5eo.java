package me.mioclient;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import net.minecraft.item.Item;

public final class m$$EC88VOgWty5GCvEYM4uVK3c9UWh6yeHDX1NryW28ug3vYdyGkw6k1mWs0dyuXLrJbND3md2MK1xH76Pq2bNvfsyKLfrDIr5eo
   implements JsonDeserializer,
   JsonSerializer {
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final Object[] a = new Object[18];
   public static final String[] b = new String[18];

   static {
      a();
      long var6 = 6966657324692973116L;
      long var10002 = 1572624622249160348L ^ var6;
      byte var10001 = -1;
      long var4 = var10002;
      āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = (int)var4;
      long var2 = 6051434213205553495L;
      var10002 = 7907317758422038371L ^ var2;
      var10001 = -1;
      long var0 = var10002;
      āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"Ü">(
         var0, 820761819482262L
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
               var10 = b(724931585406857L);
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
               var21 = b(724931585406857L);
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
               var21 = b(724931585406857L);
            }
         }
      }
   }

   public static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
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

   public static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 245 && var6 != 'q' && var6 != 200 && var6 != 237) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 248) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 220) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 245) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'q') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 200) {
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
            "me/mioclient/m$$EC88VOgWty5GCvEYM4uVK3c9UWh6yeHDX1NryW28ug3vYdyGkw6k1mWs0dyuXLrJbND3md2MK1xH76Pq2bNvfsyKLfrDIr5eo"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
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
               case 0 -> 22;
               case 1 -> 46;
               case 2 -> 56;
               case 3 -> 5;
               case 4 -> 36;
               case 5 -> 17;
               case 6 -> 16;
               case 7 -> 58;
               case 8 -> 50;
               case 9 -> 48;
               case 10 -> 38;
               case 11 -> 49;
               case 12 -> 26;
               case 13 -> 44;
               case 14 -> 53;
               case 15 -> 32;
               case 16 -> 14;
               case 17 -> 8;
               case 18 -> 13;
               case 19 -> 37;
               case 20 -> 30;
               case 21 -> 59;
               case 22 -> 2;
               case 23 -> 23;
               case 24 -> 1;
               case 25 -> 28;
               case 26 -> 33;
               case 27 -> 39;
               case 28 -> 21;
               case 29 -> 47;
               case 30 -> 34;
               case 31 -> 51;
               case 32 -> 25;
               case 33 -> 10;
               case 34 -> 63;
               case 35 -> 62;
               case 36 -> 0;
               case 37 -> 7;
               case 38 -> 60;
               case 39 -> 54;
               case 40 -> 31;
               case 41 -> 45;
               case 42 -> 12;
               case 43 -> 52;
               case 44 -> 15;
               case 45 -> 43;
               case 46 -> 35;
               case 47 -> 3;
               case 48 -> 24;
               case 49 -> 11;
               case 50 -> 40;
               case 51 -> 29;
               case 52 -> 42;
               case 53 -> 19;
               case 54 -> 57;
               case 55 -> 55;
               case 56 -> 6;
               case 57 -> 41;
               case 58 -> 4;
               case 59 -> 27;
               case 60 -> 9;
               case 61 -> 18;
               case 62 -> 20;
               default -> 61;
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

   public static void a() {
      a[0] = "V\u0011-\u000e\u0016UV\u0011:R\u001aZLZ:L\u001aOK+h\u0017B\u000e";
      a[1] = int.class;
      b[1] = "java/lang/Integer";
      a[2] = "\u0015E!\u0017(E\u0019M \\aM\u0005E\"\u0017\u0005Y\u0019D\tU*G\u0013D8";
      a[3] = "kVzg_ve_=oXm(^p.WHSA:BQH2cagcwn[\rmAkCA\u0011P\u007foN\n\u0010F_N6a&__*pxbpPO5y\u00048t|2`dP~_idgO]USz0mwXTF$<aqo}%ydVg\u00016~[Mc\u000b,{\u0002hn\u0007%B[";
      a[4] = long.class;
      b[4] = "java/lang/Long";
      a[5] = "Pi\u0010oo_^`WghD\u0013a\u001a&Cs\u00054hMagIu\u000bEEFxUs6sfv?];SgU:GgNte=pp\u007fg\u000f4Ke5FdhGEmG\u000bg\u000foQC\rhGw^|OF\\LB\u0003Ph\fOM\u0001ED\t4VA\u000fnpt`CDGrdttt~\u000bgi";
      a[6] = "L~o\u0003\u00110Gq~LM9@s|\u0001Krrfi\u0007";
      a[7] = "|:fbaap2g)(il:ebL}p;X)tg~9b6gzv:e\u000fi`k0s8";
      a[8] = "4&4T\u000bp?)%\u001blr*\"%PW";
      a[9] = "J\u0006YT\u000e!F\u000eX\u001fG)Z\u0006ZT#=F\u0007p\u001f\u001a+[\u0000U\u0016\u00004H\u001d]\u0015\u0007\rF\u0007@\u001f\u0011:";
      a[10] = "\u0000E;hAe\u000bJ*' k\u0000A.}";
      a[11] = "yEy5id:\u001dc#\u0005Dr]9==h\u0001MHqO+\u0004K{0c' GC\u0002Cs9bIv\u007f]:Pl\bbD\u0003\u0014luf%)q2v8^8Cu\fAv|Gd.\\H#LV\u000e4}\u0002GNpwcsGB7WY\u0005@C/TQ\u001f~0+a]\u0011QE>\u007f\"!\u0017[L?e=\u001227cv3\u0013\tuna8Qnv5xr,";
      a[12] = "V!apg@\u0017 r!\u0015\u001bAuagd\u0011 \t(@d1\u0011bM~l!Viuzp\u0001]\u0005Xe|\u0007T\u0013~{R\u000f)\u0010(x+.$3mJT\u0019\u0000\u0012(\\/.]&N*q\u0012\u0003\bh\"w@\u000f&| I\u001c\u00170(^E\u0013R&NHQ3 0acn@\u000b\u0012+J%!\\\u0017#\u001a,\u0005\u0006!/}n\u0002\u0012f\u0013&~\u0012Vej}$\u0011\u0006Y-q|D\u0002e+fj\u0014m=sy/\u0013\u0015+(q\u0015";
      a[13] = "SXPFTW\u0003FGXdO\u0007DQJ#_n\u0019G\\\u001fL\t\u001a\u001cEU1SXPFTW\u0003FGXd";
      a[14] = "H(&7<\u0004^s.\r4\u0011P(\"a\u0006C\u001cwx\rh\u0017W38jkLNyEi1\u001f\u0016%=\u007fj\u0017,";
      a[15] = "\u0006Y}+T\u001fGXnz&D\u0011\r}<WNpq4\u001bWnA\u001aQ%_~\u0006\u0011i!C^\r}D>OX\u0004kb aPyh4#\u0018qtKq\u0011gFPj4\u0007\u001cq\r^RqBMSptyD\u001f_^`{zCGH4\u0005vL\u0002^R\u0013blpH}8]\u001f[j7\u0011\u0016~\fo?ABA^\u001bb9T\u001aV!3*J\u001a\u0001XhpIJ=\u001co{\u0016[_H~&W!\u0004Zd9\u001aFF]p~&";
      a[16] = "\u0013\u0011tjD\u001eQ\u0016`-x\u0016G\u0016Vi9\u001fVj&y\u0003\u0002W\r%\"\u001aH*";
      a[17] = ",@!l\u000bB:\u001b)V\u0003W4@%:1\u0005x\u0010zV\u0002Z+\u001a/.\u0014\u0001# {=\u001dA5Gxf\u0004\u000bH";
   }

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public JsonElement m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      Item var1, Type var2, JsonSerializationContext var3
   ) {
      return new JsonPrimitive(a<"Ü">(a<"Ü">(var1, 1198963392462400L), 972713362951656L));
   }

   public Item m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      JsonElement var1, Type var2, JsonDeserializationContext var3
   ) {
      return a<"Ü">(a<"ø">(var1, 1172356549577495L), 1030812739072640L);
   }
}
