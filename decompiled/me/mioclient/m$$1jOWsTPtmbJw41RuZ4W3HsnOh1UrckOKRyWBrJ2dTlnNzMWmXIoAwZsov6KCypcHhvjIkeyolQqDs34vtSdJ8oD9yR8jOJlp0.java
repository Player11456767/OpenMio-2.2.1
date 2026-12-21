package me.mioclient;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import me.mioclient.m..RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import net.minecraft.client.network.PlayerListEntry;

public class m$$1jOWsTPtmbJw41RuZ4W3HsnOh1UrckOKRyWBrJ2dTlnNzMWmXIoAwZsov6KCypcHhvjIkeyolQqDs34vtSdJ8oD9yR8jOJlp0
   implements ArgumentType,
   RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82 {
   public static final List m$$kYr5kpRX5rtx4zH3Eu0mwJqcWEZm0lESJJj2Ll5hJkS8PjbkczMeyptlzK2TJaLOiU4ybw3bWRCoIjA6tI0diKH7e6FnR5wRA;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final long[] c;
   public static final Integer[] d;
   public static final Object[] e = new Object[27];
   public static final String[] f = new String[27];

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      a();
      String[] var12 = new String[3];
      int var16 = 0;
      String var15;
      int var17 = (var15 = (String).m$$tL7qg0cX2RbVj6C388Zr6f0TsSnx4zBeH8Es9ke8mgHhvLM3QaDoGpFTIcluPoT80MFHxTWdp5pZvAPhQd5F0xgRN7DLHSNeg<"6iWLeb3uNZyNeSI7U1NS",1014776705>())
         .length();
      char var14 = 3;
      int var13 = -1;

      while (true) {
         char[] var10002;
         label56: {
            char[] var10003 = var15.substring(++var13, var13 + var14).toCharArray();
            int var10004 = var10003.length;
            int var18 = 0;
            byte var33 = 53;
            var10002 = var10003;
            int var21 = var10004;
            byte var38;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var38 = 53;
               var10006 = var18;
            } else {
               var33 = 53;
               var21 = var10004;
               if (var10004 <= var18) {
                  break label56;
               }

               var10005 = var10003;
               var38 = 53;
               var10006 = var18;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var38 ^ switch (var18 % 7) {
                  case 0 -> 33;
                  case 1 -> 62;
                  case 2 -> 67;
                  case 3 -> 10;
                  case 4 -> 126;
                  case 5 -> 37;
                  default -> 13;
               });
               var18++;
               if (var33 == 0) {
                  var10006 = var33;
                  var10005 = var10002;
                  var38 = var33;
               } else {
                  if (var21 <= var18) {
                     break;
                  }

                  var10005 = var10002;
                  var38 = var33;
                  var10006 = var18;
               }
            }
         }

         String var35 = new String(var10002).intern();
         int var23 = -1;
         var12[var16++] = var35;
         if ((var13 += var14) >= var17) {
            long var4 = 3407189831503607489L;
            long[] var10 = new long[12];
            int var7 = 0;
            String var8;
            int var9 = (var8 = (String).m$$tL7qg0cX2RbVj6C388Zr6f0TsSnx4zBeH8Es9ke8mgHhvLM3QaDoGpFTIcluPoT80MFHxTWdp5pZvAPhQd5F0xgRN7DLHSNeg<"w19dR7OzZhrxiLIParAX",280661562>())
               .length();
            byte var6 = 0;

            label40:
            while (true) {
               var23 = var6;
               var6 += 8;
               byte[] var11 = var8.substring(var23, var6)
                  .getBytes(
                     (String).m$$tL7qg0cX2RbVj6C388Zr6f0TsSnx4zBeH8Es9ke8mgHhvLM3QaDoGpFTIcluPoT80MFHxTWdp5pZvAPhQd5F0xgRN7DLHSNeg<"OcEY46Dg9nG0E4lZ9m4v",2068266429>()
                  );
               long[] var10000 = var10;
               var23 = var7++;
               long var30 = (var11[0] & 255L) << 56
                  | (var11[1] & 255L) << 48
                  | (var11[2] & 255L) << 40
                  | (var11[3] & 255L) << 32
                  | (var11[4] & 255L) << 24
                  | (var11[5] & 255L) << 16
                  | (var11[6] & 255L) << 8
                  | var11[7] & 255L;
               byte var36 = -1;

               while (true) {
                  long var43 = var30 ^ var4;
                  switch (var36) {
                     case 0:
                        var10000[var23] = var43;
                        if (var6 >= var9) {
                           c = var10;
                           d = new Integer[12];
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                              19763, 858264859706638111L
                           );
                           long var2 = 3041479384232683264L;
                           long var32 = 652196693555611510L ^ var2;
                           byte var27 = -1;
                           long var0 = var32;
                           āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"i">(
                              var0, 1334088988975391L
                           );
                           m$$kYr5kpRX5rtx4zH3Eu0mwJqcWEZm0lESJJj2Ll5hJkS8PjbkczMeyptlzK2TJaLOiU4ybw3bWRCoIjA6tI0diKH7e6FnR5wRA = a<"i">(
                              var12[1], var12[0], var12[2], 1651467471118189L
                           );
                           return;
                        }
                        break;
                     default:
                        var10000[var23] = var43;
                        if (var6 < var9) {
                           continue label40;
                        }

                        var9 = (var8 = (String).m$$tL7qg0cX2RbVj6C388Zr6f0TsSnx4zBeH8Es9ke8mgHhvLM3QaDoGpFTIcluPoT80MFHxTWdp5pZvAPhQd5F0xgRN7DLHSNeg<"lGbGk6wR5mlZny2EAM2Z",870230685>())
                           .length();
                        var6 = 0;
                  }

                  byte var26 = var6;
                  var6 += 8;
                  var11 = var8.substring(var26, var6)
                     .getBytes(
                        (String).m$$tL7qg0cX2RbVj6C388Zr6f0TsSnx4zBeH8Es9ke8mgHhvLM3QaDoGpFTIcluPoT80MFHxTWdp5pZvAPhQd5F0xgRN7DLHSNeg<"WTyeoMKnk52XHn0mxJiu",2031728371>()
                     );
                  var10000 = var10;
                  var23 = var7++;
                  var30 = (var11[0] & 255L) << 56
                     | (var11[1] & 255L) << 48
                     | (var11[2] & 255L) << 40
                     | (var11[3] & 255L) << 32
                     | (var11[4] & 255L) << 24
                     | (var11[5] & 255L) << 16
                     | (var11[6] & 255L) << 8
                     | var11[7] & 255L;
                  var36 = 0;
               }
            }
         }

         var14 = var15.charAt(var13);
      }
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

   public static Class b(long var0) {
      Class var3 = null;
      int var2 = a(var0);
      Object var4 = e[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(f[var2]);
            e[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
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
      Object var3 = e[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = f[var2];
         int var5 = var4.indexOf(8);
         Class var6 = b(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = b(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = a(var10, var8, var9);
            if (var11 != null) {
               e[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = b(var12[var13], var8, var9);
                  if (var11 != null) {
                     e[var2] = var11;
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
               var10 = b(72743398976496L);
            }
         }
      }
   }

   public static Method d(long var0) {
      int var2 = a(var0);
      Object var3 = e[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = f[var2];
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
               e[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = b(72743398976496L);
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
                     e[var2] = var17;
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
               var21 = b(72743398976496L);
            }
         }
      }
   }

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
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
         if (var6 != 'p' && var6 != 232 && var6 != 165 && var6 != 212) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'b') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'i') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'p') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 232) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 165) {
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
            "me/mioclient/m$$1jOWsTPtmbJw41RuZ4W3HsnOh1UrckOKRyWBrJ2dTlnNzMWmXIoAwZsov6KCypcHhvjIkeyolQqDs34vtSdJ8oD9yR8jOJlp0"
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

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29226;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }

   public static int a(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (f[var2] != null) {
         return var2;
      } else {
         Object var3 = e[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 51;
               case 1 -> 6;
               case 2 -> 25;
               case 3 -> 47;
               case 4 -> 7;
               case 5 -> 12;
               case 6 -> 49;
               case 7 -> 34;
               case 8 -> 9;
               case 9 -> 27;
               case 10 -> 10;
               case 11 -> 1;
               case 12 -> 22;
               case 13 -> 31;
               case 14 -> 45;
               case 15 -> 63;
               case 16 -> 28;
               case 17 -> 16;
               case 18 -> 43;
               case 19 -> 44;
               case 20 -> 21;
               case 21 -> 0;
               case 22 -> 59;
               case 23 -> 5;
               case 24 -> 29;
               case 25 -> 23;
               case 26 -> 33;
               case 27 -> 62;
               case 28 -> 50;
               case 29 -> 55;
               case 30 -> 30;
               case 31 -> 18;
               case 32 -> 11;
               case 33 -> 41;
               case 34 -> 36;
               case 35 -> 26;
               case 36 -> 56;
               case 37 -> 19;
               case 38 -> 35;
               case 39 -> 20;
               case 40 -> 60;
               case 41 -> 46;
               case 42 -> 61;
               case 43 -> 58;
               case 44 -> 2;
               case 45 -> 24;
               case 46 -> 39;
               case 47 -> 42;
               case 48 -> 32;
               case 49 -> 14;
               case 50 -> 54;
               case 51 -> 52;
               case 52 -> 38;
               case 53 -> 40;
               case 54 -> 15;
               case 55 -> 37;
               case 56 -> 48;
               case 57 -> 17;
               case 58 -> 13;
               case 59 -> 57;
               case 60 -> 3;
               case 61 -> 4;
               case 62 -> 53;
               default -> 8;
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

            f[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static void a() {
      e[0] = "\u0007*o\u007fh\u000b\u0019\"u0\n\u0017\u001e?";
      e[1] = "C\u0013qW\u00158H\u001c`\u0018t6C\u0017dB";
      e[2] = "l|e-a\u0004bu\"%f\u001f/todi:Tk%\bo:5I~-]\u0005iq\u0012'\u007f\u0019Dk\u000e\u001aA\u001dI \u000f\fa<1K9\u0015aXwR}:n=2S\u001brJ\u000e5J{\u001a@-nNx\u0005c'TP/'I*Sl;v_\u0003hW:3Z$`+)4e?d!31<\u001ai-:\be";
      e[3] = long.class;
      f[3] = "java/lang/Long";
      e[4] = int.class;
      f[4] = "java/lang/Integer";
      e[5] = "90E\u0003f.0>FJ%#(6OLo(?-\u0006~\u007f331O\u007fn >:Z";
      e[6] = "Rq\u0002}31Y~\u00132N)Jy\u001a{";
      e[7] = "\t4Li@4\u0000:O \u0003:\u001f/I+D9D\u001c@*H\u000b\u00184G.A>";
      e[8] = "bj02\u0012dbj'n\u001ekx!'p\u001e~\u007fPr(O";
      e[9] = "\u00159c\"C;\u00159t~O4\u000frt`O!\b\u0003!?\u001a";
      e[10] = "z\u00133boDd\u001b)-\u0002^|\u001e `5X\u007f\u001c";
      e[11] = "Rm\n#\fQLe\u0010lQPJi\u001d/\fwL~\u0019#O";
      e[12] = ":%R#t\u001c$-Hl<\u001c>'P+5\u0007~\u0002Q,9\u001d9+J";
      e[13] = "\u001e%VOWZ\u001e%A\u0013[U\u0004nA\r[@\u0003\u001f\u0010P\r\u0001";
      e[14] = "*1~`Z\u001d#?})\u0019\u0010;7t/S\u001b,,==B\u0015.;`:^\u001d'p@;P\u0015,-g'X\u001c:\u001cf'[\u0016,,";
      e[15] = "~[d7\u0013>`S~x^$zYg$O.zN<\u0015R&dVw\"\\)x_T#I>f_";
      e[16] = "u6g;-\u0014{? 3*\u000f6>mru\u0011W\u0004:\u0002\u0014\u000fu1\u0003!pJJ&\u0013b\u0013HP '\u0019,JM!*=\u000b0J*\u001e\u001461*7\u001d:*5b\u001e\u001e;\u001c2w\u0012>\f7\u0014ne\u0002\u0015=\u000b{\u001b! .2s609(*i\u0017:ep\rl\u0000-\u001c|\u0014\\j0\u0004|\u0011W\u0019%&t";
      e[17] = "&:\u0015>1b}j\u0010zCg\u007f\u007fi4$|fmSt,r{\u0007Y9?8dg\u0002i:|\u0016";
      e[18] = "3SK\rr\u0018n\u0011V\u000b\u0010#8\u001b\u0000\u0002(\u000fK\u000bqNZLN\rB\u000fv@j\u0001z=V\u0014s$pIj:p\u0016U7w#IRUJsBc7\u000bI-9r\u0005L3T\u00116\u0001]\u0011I/i\no1!\u001aH\u0001wOb\u00049\u0001{\bB>O\u0006z\u0010A6U8\t\u0014t:[\u0017|\u0001jEkQbs*\u0018e\fUM}\rj\u001b0Il\u0016q\u0010W\b+\u0006vj";
      e[19] = "\u0019f9^\u0004\u001bLkb\u0004;\u0010Jqc^W\"\u001d=3\u0001;JHac\bVJ^7i9";
      e[20] = "p\b\u001d\u001dXG#\u0014\\\u001ehFs\u0015_\u0016h\u0005x\fYG\u0007P$\u0004\u001d{RBq\u0017^\u001c\u0013\u0005a\u0010$G\u000bNd\u0004]\u0014Q^|o";
      e[21] = "%%\u0012\u0002\u001b\u0013c:\u0014Dv\u0012u+\u001f\u001c\u001a \"fAEvJz;\u000e\u0004\u0019\u000bt-@{";
      e[22] = ").\u0017 \rp)8A*<fj;\u0016)Y\u001d&|\u0007zN}},\u0002><";
      e[23] = "(i\r9qx\u007f&@Hv.\u0013.Iyl<p5B#\u00118hgO4r#c=20jqn*Q+a+\u0013m\rw` +:B:\u0011";
      e[24] = "\u0003\u0005\u0017\u001eybVY\u001fZEwU\u000e\u001889wY\u0001\u001bcynH\u0019\u001f\u001a*4X\u0001t";
      e[25] = "E\u0013\u00001gW\u0004\u001d\u0016\u007f\u0018W\u0015\r*)}UxM\u000f0fS\u0001\u001eU ~8";
      e[26] = "$\u0015\u007f\u001b0\n|\u001b \u0006\f\u000fx\u0006%\u001a`=$@{A\fZ(\u0006\u007f\u000fl\u0001x\u0003;}eS$\u001f%M6\u001b+\u0017E\u0014w\f(\u0018?\u00016U-z";
   }

   public String parse(StringReader var1, int var2) {
      return a<"b">(var1, 1692260700225592L);
   }

   public static String m$$tL7qg0cX2RbVj6C388Zr6f0TsSnx4zBeH8Es9ke8mgHhvLM3QaDoGpFTIcluPoT80MFHxTWdp5pZvAPhQd5F0xgRN7DLHSNeg(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-32, -32, -82, -82, -21, -54, 12, -94, -111, 67};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 10];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public Collection getExamples() {
      return m$$kYr5kpRX5rtx4zH3Eu0mwJqcWEZm0lESJJj2Ll5hJkS8PjbkczMeyptlzK2TJaLOiU4ybw3bWRCoIjA6tI0diKH7e6FnR5wRA;
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      return a<"i">(
         a<"b">(
            a<"b">(
               a<"b">(
                  m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724.field_3944, 1343505283670155L
               ),
               1549543935369120L
            ),
            (Function<PlayerListEntry, String>)var0 -> a<"b">(a<"b">(var0, 1544912908666897L), 1759636560090700L),
            1198273321382822L
         ),
         var2,
         1836398072534667L
      );
   }
}
