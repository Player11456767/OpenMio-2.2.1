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
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;
import me.mioclient.m..U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk;
import me.mioclient.m..UMzUbts95JkNSxbhWStV8Ed2iBf6xXdhcMJydtC5FzfYzcUNcIIHBKoMpYbgjayJ9s5ljuWZEBJIG3CDBdN8Sc3J6Gbd29oyx;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..UMzUbts95JkNSxbhWStV8Ed2iBf6xXdhcMJydtC5FzfYzcUNcIIHBKoMpYbgjayJ9s5ljuWZEBJIG3CDBdN8Sc3J6Gbd29oyx.m..zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8;
import me.mioclient.mixin.m..gl3EfLevy2HeXfmH3nGBAdrJgvseio5Dg5ySK0uWKWMcq2TqrBI7zUspmnI48A87k5xeRsaIk77R8tNALW9TMZhOs90axM5Zf;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.util.InputUtil.Type;
import net.minecraft.util.InvalidIdentifierException;

public class m$$0cBEPKLQ6ab3e3WeUfQruAmLQn3tNYkGsamIWSNohC86wrKuXbylyfyX42FkUVrpNF7Wyrt5ZwJsA75e04SfeymRi5xbu8gbI implements ArgumentType {
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] a;
   public static final String[] b;
   public static final long[] c;
   public static final Integer[] d;
   public static final Object[] e = new Object[39];
   public static final String[] f = new String[39];

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      a();
      String[] var17 = new String[5];
      int var15 = 0;
      String var14;
      int var16 = (var14 = (String).m$$02u6kNXUpHd2mzS8rKbcczd7l3zJ70nZYjf6aAntsk9k1KHBpP3v6QfSUf2Ewvbw9sHNma4BGV47LPdgToQ2h1pdNyOr4AtHb<"yA9VWKC1zC82GHMcMJQE",1925681987>())
         .length();
      char var13 = '\r';
      int var21 = -1;

      label70:
      while (true) {
         byte var10000 = 101;
         String var10001 = var14.substring(++var21, var21 + var13);
         byte var10002 = -1;

         while (true) {
            label65: {
               char[] var45 = var10001.toCharArray();
               int var10004 = var45.length;
               int var18 = 0;
               byte var48 = var10000;
               var38 = var45;
               int var28 = var10004;
               byte var55;
               char[] var61;
               int var10006;
               if (var10004 <= 1) {
                  var61 = var45;
                  var55 = var10000;
                  var10006 = var18;
               } else {
                  var48 = var10000;
                  var28 = var10004;
                  if (var10004 <= var18) {
                     break label65;
                  }

                  var61 = var45;
                  var55 = var10000;
                  var10006 = var18;
               }

               while (true) {
                  var61[var10006] = (char)(var61[var10006] ^ var55 ^ switch (var18 % 7) {
                     case 0 -> 121;
                     case 1 -> 30;
                     case 2 -> 126;
                     case 3 -> 90;
                     case 4 -> 26;
                     case 5 -> 57;
                     default -> 72;
                  });
                  var18++;
                  if (var48 == 0) {
                     var10006 = var48;
                     var61 = var38;
                     var55 = var48;
                  } else {
                     if (var28 <= var18) {
                        break;
                     }

                     var61 = var38;
                     var55 = var48;
                     var10006 = var18;
                  }
               }
            }

            String var50 = new String(var38).intern();
            switch (var10002) {
               case 0:
                  var17[var15++] = var50;
                  if ((var21 += var13) >= var16) {
                     a = var17;
                     b = new String[5];
                     long var4 = 2562852056510793481L;
                     long[] var10 = new long[15];
                     int var7 = 0;
                     String var8;
                     int var9 = (var8 = (String).m$$02u6kNXUpHd2mzS8rKbcczd7l3zJ70nZYjf6aAntsk9k1KHBpP3v6QfSUf2Ewvbw9sHNma4BGV47LPdgToQ2h1pdNyOr4AtHb<"nGbApA0FvigDnoRE0WZ3",1724834500>())
                        .length();
                     byte var6 = 0;

                     label44:
                     while (true) {
                        byte var30 = var6;
                        var6 += 8;
                        byte[] var11 = var8.substring(var30, var6)
                           .getBytes(
                              (String).m$$02u6kNXUpHd2mzS8rKbcczd7l3zJ70nZYjf6aAntsk9k1KHBpP3v6QfSUf2Ewvbw9sHNma4BGV47LPdgToQ2h1pdNyOr4AtHb<"LllLlrdbUs5w8t4oYutQ",1872593134>()
                           );
                        long[] var23 = var10;
                        int var31 = var7++;
                        long var42 = (var11[0] & 255L) << 56
                           | (var11[1] & 255L) << 48
                           | (var11[2] & 255L) << 40
                           | (var11[3] & 255L) << 32
                           | (var11[4] & 255L) << 24
                           | (var11[5] & 255L) << 16
                           | (var11[6] & 255L) << 8
                           | var11[7] & 255L;
                        byte var51 = -1;

                        while (true) {
                           long var60 = var42 ^ var4;
                           switch (var51) {
                              case 0:
                                 var23[var31] = var60;
                                 if (var6 >= var9) {
                                    c = var10;
                                    d = new Integer[15];
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
                                       4193, 5142726483591636440L
                                    );
                                    long var2 = 2010128004065500608L;
                                    long var44 = 8143415690718005838L ^ var2;
                                    byte var33 = -1;
                                    long var0 = var44;
                                    āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"e">(
                                       var0, 2029762309996014L
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 var23[var31] = var60;
                                 if (var6 < var9) {
                                    continue label44;
                                 }

                                 var9 = (var8 = (String).m$$02u6kNXUpHd2mzS8rKbcczd7l3zJ70nZYjf6aAntsk9k1KHBpP3v6QfSUf2Ewvbw9sHNma4BGV47LPdgToQ2h1pdNyOr4AtHb<"f6b5Wp7qjav6maYPAdOE",462530579>())
                                    .length();
                                 var6 = 0;
                           }

                           byte var32 = var6;
                           var6 += 8;
                           var11 = var8.substring(var32, var6)
                              .getBytes(
                                 (String).m$$02u6kNXUpHd2mzS8rKbcczd7l3zJ70nZYjf6aAntsk9k1KHBpP3v6QfSUf2Ewvbw9sHNma4BGV47LPdgToQ2h1pdNyOr4AtHb<"toA1R9p6oTtZeEPw7YyU",381381985>()
                              );
                           var23 = var10;
                           var31 = var7++;
                           var42 = (var11[0] & 255L) << 56
                              | (var11[1] & 255L) << 48
                              | (var11[2] & 255L) << 40
                              | (var11[3] & 255L) << 32
                              | (var11[4] & 255L) << 24
                              | (var11[5] & 255L) << 16
                              | (var11[6] & 255L) << 8
                              | var11[7] & 255L;
                           var51 = 0;
                        }
                     }
                  }

                  var13 = var14.charAt(var21);
                  break;
               default:
                  var17[var15++] = var50;
                  if ((var21 += var13) < var16) {
                     var13 = var14.charAt(var21);
                     continue label70;
                  }

                  var16 = (var14 = (String).m$$02u6kNXUpHd2mzS8rKbcczd7l3zJ70nZYjf6aAntsk9k1KHBpP3v6QfSUf2Ewvbw9sHNma4BGV47LPdgToQ2h1pdNyOr4AtHb<"iPHH9n6l5ZORuF1px79V",201939471>())
                     .length();
                  var13 = 5;
                  var21 = -1;
            }

            var10000 = 60;
            var10001 = var14.substring(++var21, var21 + var13);
            var10002 = 0;
         }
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
               var10 = b(1354743497448611L);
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
               var21 = b(1354743497448611L);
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
               var21 = b(1354743497448611L);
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
            "me/mioclient/m$$0cBEPKLQ6ab3e3WeUfQruAmLQn3tNYkGsamIWSNohC86wrKuXbylyfyX42FkUVrpNF7Wyrt5ZwJsA75e04SfeymRi5xbu8gbI"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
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
         if (var6 != 'r' && var6 != 208 && var6 != 'R' && var6 != 'B') {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 233) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'e') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'r') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 208) {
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

   public static String a(int var0, int var1) {
      int var2 = (var0 ^ -8932) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 99;
            case 1 -> 179;
            case 2 -> 175;
            case 3 -> 79;
            case 4 -> 56;
            case 5 -> 157;
            case 6 -> 252;
            case 7 -> 127;
            case 8 -> 20;
            case 9 -> 160;
            case 10 -> 146;
            case 11 -> 128;
            case 12 -> 245;
            case 13 -> 62;
            case 14 -> 149;
            case 15 -> 237;
            case 16 -> 14;
            case 17 -> 232;
            case 18 -> 233;
            case 19 -> 238;
            case 20 -> 177;
            case 21 -> 32;
            case 22 -> 22;
            case 23 -> 88;
            case 24 -> 171;
            case 25 -> 48;
            case 26 -> 34;
            case 27 -> 150;
            case 28 -> 239;
            case 29 -> 9;
            case 30 -> 125;
            case 31 -> 216;
            case 32 -> 194;
            case 33 -> 176;
            case 34 -> 221;
            case 35 -> 25;
            case 36 -> 142;
            case 37 -> 63;
            case 38 -> 214;
            case 39 -> 170;
            case 40 -> 217;
            case 41 -> 242;
            case 42 -> 1;
            case 43 -> 61;
            case 44 -> 136;
            case 45 -> 188;
            case 46 -> 52;
            case 47 -> 180;
            case 48 -> 231;
            case 49 -> 215;
            case 50 -> 224;
            case 51 -> 59;
            case 52 -> 255;
            case 53 -> 184;
            case 54 -> 75;
            case 55 -> 131;
            case 56 -> 118;
            case 57 -> 199;
            case 58 -> 91;
            case 59 -> 253;
            case 60 -> 124;
            case 61 -> 69;
            case 62 -> 182;
            case 63 -> 174;
            case 64 -> 87;
            case 65 -> 220;
            case 66 -> 77;
            case 67 -> 101;
            case 68 -> 24;
            case 69 -> 42;
            case 70 -> 137;
            case 71 -> 248;
            case 72 -> 163;
            case 73 -> 192;
            case 74 -> 72;
            case 75 -> 246;
            case 76 -> 16;
            case 77 -> 33;
            case 78 -> 226;
            case 79 -> 162;
            case 80 -> 58;
            case 81 -> 234;
            case 82 -> 133;
            case 83 -> 97;
            case 84 -> 148;
            case 85 -> 140;
            case 86 -> 129;
            case 87 -> 254;
            case 88 -> 151;
            case 89 -> 203;
            case 90 -> 185;
            case 91 -> 183;
            case 92 -> 108;
            case 93 -> 112;
            case 94 -> 178;
            case 95 -> 212;
            case 96 -> 247;
            case 97 -> 198;
            case 98 -> 27;
            case 99 -> 36;
            case 100 -> 106;
            case 101 -> 83;
            case 102 -> 135;
            case 103 -> 29;
            case 104 -> 43;
            case 105 -> 107;
            case 106 -> 54;
            case 107 -> 121;
            case 108 -> 28;
            case 109 -> 167;
            case 110 -> 40;
            case 111 -> 213;
            case 112 -> 8;
            case 113 -> 26;
            case 114 -> 51;
            case 115 -> 250;
            case 116 -> 189;
            case 117 -> 55;
            case 118 -> 201;
            case 119 -> 104;
            case 120 -> 251;
            case 121 -> 95;
            case 122 -> 223;
            case 123 -> 161;
            case 124 -> 122;
            case 125 -> 154;
            case 126 -> 153;
            case 127 -> 119;
            case 128 -> 38;
            case 129 -> 81;
            case 130 -> 240;
            case 131 -> 12;
            case 132 -> 67;
            case 133 -> 235;
            case 134 -> 173;
            case 135 -> 191;
            case 136 -> 200;
            case 137 -> 202;
            case 138 -> 0;
            case 139 -> 186;
            case 140 -> 21;
            case 141 -> 155;
            case 142 -> 82;
            case 143 -> 76;
            case 144 -> 65;
            case 145 -> 4;
            case 146 -> 195;
            case 147 -> 84;
            case 148 -> 46;
            case 149 -> 6;
            case 150 -> 85;
            case 151 -> 210;
            case 152 -> 18;
            case 153 -> 197;
            case 154 -> 98;
            case 155 -> 90;
            case 156 -> 206;
            case 157 -> 49;
            case 158 -> 208;
            case 159 -> 44;
            case 160 -> 7;
            case 161 -> 103;
            case 162 -> 243;
            case 163 -> 113;
            case 164 -> 109;
            case 165 -> 158;
            case 166 -> 50;
            case 167 -> 45;
            case 168 -> 165;
            case 169 -> 159;
            case 170 -> 139;
            case 171 -> 66;
            case 172 -> 73;
            case 173 -> 207;
            case 174 -> 2;
            case 175 -> 89;
            case 176 -> 147;
            case 177 -> 60;
            case 178 -> 100;
            case 179 -> 205;
            case 180 -> 209;
            case 181 -> 172;
            case 182 -> 47;
            case 183 -> 35;
            case 184 -> 193;
            case 185 -> 17;
            case 186 -> 71;
            case 187 -> 74;
            case 188 -> 132;
            case 189 -> 156;
            case 190 -> 241;
            case 191 -> 39;
            case 192 -> 236;
            case 193 -> 80;
            case 194 -> 228;
            case 195 -> 19;
            case 196 -> 225;
            case 197 -> 229;
            case 198 -> 141;
            case 199 -> 244;
            case 200 -> 116;
            case 201 -> 15;
            case 202 -> 68;
            case 203 -> 78;
            case 204 -> 115;
            case 205 -> 23;
            case 206 -> 166;
            case 207 -> 211;
            case 208 -> 143;
            case 209 -> 144;
            case 210 -> 130;
            case 211 -> 70;
            case 212 -> 111;
            case 213 -> 30;
            case 214 -> 94;
            case 215 -> 230;
            case 216 -> 3;
            case 217 -> 37;
            case 218 -> 93;
            case 219 -> 96;
            case 220 -> 123;
            case 221 -> 53;
            case 222 -> 187;
            case 223 -> 31;
            case 224 -> 222;
            case 225 -> 249;
            case 226 -> 120;
            case 227 -> 168;
            case 228 -> 126;
            case 229 -> 57;
            case 230 -> 204;
            case 231 -> 13;
            case 232 -> 102;
            case 233 -> 138;
            case 234 -> 169;
            case 235 -> 114;
            case 236 -> 152;
            case 237 -> 105;
            case 238 -> 92;
            case 239 -> 110;
            case 240 -> 190;
            case 241 -> 181;
            case 242 -> 86;
            case 243 -> 219;
            case 244 -> 134;
            case 245 -> 5;
            case 246 -> 11;
            case 247 -> 64;
            case 248 -> 164;
            case 249 -> 145;
            case 250 -> 218;
            case 251 -> 10;
            case 252 -> 41;
            case 253 -> 196;
            case 254 -> 117;
            default -> 227;
         };
         int var5 = (var1 & 0xFF) - var4;
         if (var5 < 0) {
            var5 += 256;
         }

         int var6 = ((var1 & 65535) >>> 8) - var4;
         if (var6 < 0) {
            var6 += 256;
         }

         for (int var7 = 0; var7 < var3.length; var7++) {
            int var8 = var7 % 2;
            char var10002 = var3[var7];
            if (var8 == 0) {
               var3[var7] = (char)(var10002 ^ var5);
               var5 = ((var5 >>> 3 | var5 << 5) ^ var3[var7]) & 0xFF;
            } else {
               var3[var7] = (char)(var10002 ^ var6);
               var6 = ((var6 >>> 3 | var6 << 5) ^ var3[var7]) & 0xFF;
            }
         }

         b[var2] = new String(var3).intern();
      }

      return b[var2];
   }

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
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
               case 0 -> 44;
               case 1 -> 59;
               case 2 -> 7;
               case 3 -> 20;
               case 4 -> 28;
               case 5 -> 36;
               case 6 -> 42;
               case 7 -> 17;
               case 8 -> 19;
               case 9 -> 56;
               case 10 -> 18;
               case 11 -> 34;
               case 12 -> 37;
               case 13 -> 48;
               case 14 -> 31;
               case 15 -> 11;
               case 16 -> 63;
               case 17 -> 32;
               case 18 -> 13;
               case 19 -> 23;
               case 20 -> 62;
               case 21 -> 5;
               case 22 -> 4;
               case 23 -> 12;
               case 24 -> 22;
               case 25 -> 45;
               case 26 -> 9;
               case 27 -> 58;
               case 28 -> 38;
               case 29 -> 53;
               case 30 -> 24;
               case 31 -> 27;
               case 32 -> 29;
               case 33 -> 39;
               case 34 -> 25;
               case 35 -> 60;
               case 36 -> 2;
               case 37 -> 14;
               case 38 -> 51;
               case 39 -> 3;
               case 40 -> 26;
               case 41 -> 15;
               case 42 -> 49;
               case 43 -> 47;
               case 44 -> 50;
               case 45 -> 46;
               case 46 -> 30;
               case 47 -> 43;
               case 48 -> 8;
               case 49 -> 52;
               case 50 -> 54;
               case 51 -> 57;
               case 52 -> 6;
               case 53 -> 35;
               case 54 -> 55;
               case 55 -> 61;
               case 56 -> 1;
               case 57 -> 0;
               case 58 -> 41;
               case 59 -> 16;
               case 60 -> 40;
               case 61 -> 21;
               case 62 -> 10;
               default -> 33;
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

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13749;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }

   public static void a() {
      e[0] = "\u001cML\u0000\u000e\f\u001cM[\\\u0002\u0003\u0006\u0006[B\u0002\u0016\u0001w\n\u001fTW";
      e[1] = "\u0010\u000fD\u001d-\n\u001b\u0000URP\u0012\b\u0007\\\u001b";
      e[2] = boolean.class;
      f[2] = "java/lang/Boolean";
      e[3] = "Wl{/!z^bxfbwFjq`(|Qq8r9rSfeu%zZ-Et+rQpbh#{GAch qQq";
      e[4] = "X9\u0014 @\u001cS6\u0005o-\u0018S*1$\u001f\u0005W6\u0001$";
      e[5] = "H\u001fA]H*H\u001fV\u0001D%RTV\u001fD0U%\u0006E\u0012v\u0002\u0019Y\u0012V0yI\u0005E";
      e[6] = "\u001bTf\u001f\u0003/\u001fIf\u000e\u001e/\\F)\u0019\u00193\u0006I$D\u0004(\u0006Sf#\u00032@o*\u0000\b%\u0006m)\u001a";
      e[7] = "\u0007h(\nEA\u0019`2E\rA\u0003j*\u0002\u0004ZCK7(\u0004Z\u001e|3\u000e\u0019";
      e[8] = void.class;
      f[8] = "java/lang/Void";
      e[9] = "g\u0014^\u0006NSy\u001cDI\u0003Ic\u0016]\u0015\u0012Cc\u0001\u0006$\u000fK}\u0019M\u0013\u0001Da\u0010n\u0012\u0014S\u007f\u0010";
      e[10] = "~\u000bx\u0001Sep\u0002?\tT~=\u0003rH\niQ+\u0006'v[%\u000f4__9D\u000b\u0003\nkxf/; kd \u001a\u00185QM`\u000f;%mY]\u0001>/\u0002<d\u001c\u001d\u0019bhj\u0002/\nCR'\\\u0010\u0007o\\a\u001e\u0018*\r]j\u001c\"Y`}Y\u001d\u0017[\u000fo#Z\u0005\n_s~<?YBhfV1\u000es";
      e[11] = "\u0014\u00169\u0002\u0007k\u001d\u0018:KDf\u0005\u00103M\u000em\u0012\u000bz\u007f\u001ev\u001e\u00173~\u000fe\u0013\u001c&";
      e[12] = int.class;
      f[12] = "java/lang/Integer";
      e[13] = "\u0006Y\n3\u0019l\bPM;\u001ewEQ\u0000z%N\u0011iF*\u0003:^vO\u0010#{\tTs\r\u0004USy@l\u0019A\r\n\\\u0006\u0014k\bqn'\u0014w(\tb$\u0016Z\u0011_q\u0010\u0013J\"tf\u0015\u001fN\u001beF9\u001ab\u0012v\u001d-Eo\u0001Is\u00045A!ucm3G)Xjf#`Xv\u0012\u0019\u0012gY\u0005K'\b";
      e[14] = "yCO/!LgKU`CVpCU+";
      e[15] = ">j<?\n@>j+c\u0006O$!+}\u0006Z#P{'P\u001c";
      e[16] = "#9=1\u0007J(6,~`H==,5[";
      e[17] = "9\u000e\u001cJ\u0005A7\u0007[B\u0002Zz\u0006\u0016\u0003\r\u007f\u0001\u0019\\o\u000b\u007f`;\u0007J9@<\u0003k@\u001b\\\u0011\u0019w}%X\u001cRvk\u0005yd9@r\u0005\u001d\" \u0004]\nxg!b\u0015.K`8\u0002}$h;<\u0001b\u0007b\u0001\"V@-o\u0006\u001eB\u0011;F=%CT>a5YPS\u0001z1SJVX_<_Co\u0001";
      e[18] = long.class;
      f[18] = "java/lang/Long";
      e[19] = "\u0014w\u0017N\u001dq\u001fx\u0006\u0001|\u007f\u0014s\u0002[";
      e[20] = "\u0018T\u0002\u0004DU\nY\t}PE\u000fV\t\u0011b\u0012L\u000fUC5\u0011JR\u001c\u001fOWB\rV}\f\u0011\u0017D\f\u0007J\u0019H\u000enDW\u0011\u001a]\u0013\u000f\r\u0018\u00026";
      e[21] = "\u0016:ir\nEP268hCHGj\u007f\u0005EdjvmhVF2|r\b\u0001N26\u0000Q\u0006Kqoz\u0017\u000e\u0014;\r";
      e[22] = "bb\u00108U#!lY;;)%c\u000eh@.X5XaI0\"sP>\u0003Rbb\u00108U#!lY;;";
      e[23] = "oC\u0005\u0007zd)KZM\u0018b1>\u0006\nud\u001d\u0013\u001a\u0018\u0018'o\u001e\u0013\u0017bagAYu";
      e[24] = "],#\u000fKvQh9Nti\u0006/\u0004\u001f\u001fgah(K\u0004g\u0007-2G\u0014\u0007\\..\u0012\u0016d\u001e7v\u001bt";
      e[25] = "UA'yTlT\u001e1ddz\b\u0015$\\\u0018z\u0004\u001a'\u0007]9\u0001\u000e*}\u001b1^DH";
      e[26] = "8cS;q<}c\u00021\u0017?i'X&{\r=g\u0004}\u0017jj$Z1t#egYA";
      e[27] = "=M\u001eS\u0015\u000b~CWP{\u0015j_5\u0003\u001e\u0013fE\u000e\b\u0014z>\u001a\u000b\u001c\u0019\u0000x\u0012TV{";
      e[28] = "r^\u0003F(J|MNOCh(D\u0003U{D[Tr\u0019\t\u0007^RAX%\u000bz^yj\u0005_c{s\u001e9q`IV`$hY\rV\u001d \tsh\b\u001e~rbZOd\u0007Z&^^F\u001adyUlfrQX^t\u00181O)^x_\u0011u_YyG\u0012}Eg\nC'qKH\u007fV9\u000e{\u000ea$(R)OTG}[`D3\u0014-I{EP]\"\nx5";
      e[29] = "1+}]\f\u0011r%4^b\nv$h\f,\u001dw8v\rb^e#e\u0003\r_0;k`";
      e[30] = "MuPEUY\u000b}\u000f\u000f7Y\u00194P^\\N=(P7\u000e\u001a\u0010>VMH\u0012Ot4\u000e\u000eG\u0006.NH\u0006\u0018LL\r\u000eSQ\u00166K\u0006\f\u001bt";
      e[31] = "_\u0002\t>\u000e\u0005\u0019\nVtl\u0003\u001cZ\bLUF\u0002I\u000f6\u0013N]\u0003m";
      e[32] = "8U|5O4~]#\u007f-5}\u0005b;V\u0011`\u0010xG\u0014we\u001ez=R\u007f:T\u0018~Owh\u0007e5\u0015~pl";
      e[33] = "pg\u0014~pS|v\u0015(\u0000FtcDult \"\u0015\"9# &@`bYf.\u001f*\u0000\u001f!t^tfZ!%T\u0012";
      e[34] = "*nBA#Dlf\u001d\u000bAD~/BZ*S\u0013lJ\u0003!Ry6\u0017^&>(;\u0016S-TrfKTA\u0007*3TQ;A\"l\u001e3";
      e[35] = "mL\u0014Q9c(LE[_`<\b\u001fL3RhHC\u0012_<h\u0010\rI%z`OG+";
      e[36] = "\u0018500\"_^=oz@YFQ,:-_je//@\u001c\u0018h& :Z\u00107lB";
      e[37] = "\u001f=LK\u0016xE!E\u0014n;I)Z\u001dns\u001d<_@\u0002rB*Bp^-_1Q\u0013\u0017\"\u001c2!AR>Y3D\u0019W|\u001cS";
      e[38] = "\u0011&lq:X\t=k\"\u0007Q\u00128t,FO\u0007B6xc[\u00198pp<\u0011{ra>eY\u0018;n}f)";
   }

   public UMzUbts95JkNSxbhWStV8Ed2iBf6xXdhcMJydtC5FzfYzcUNcIIHBKoMpYbgjayJ9s5ljuWZEBJIG3CDBdN8Sc3J6Gbd29oyx parse(StringReader var1, int var2) {
      String var3 = a<"é">(a<"é">(a<"é">(var1, 1789521889130508L), Locale.ROOT, 1510288509974083L), 2234157140097543L);

      try {
         if (a<"é">(var3, a(-8929, 27529), 2306159448761707L)) {
            return new UMzUbts95JkNSxbhWStV8Ed2iBf6xXdhcMJydtC5FzfYzcUNcIIHBKoMpYbgjayJ9s5ljuWZEBJIG3CDBdN8Sc3J6Gbd29oyx(
               a<"e">(a<"é">(a<"é">(var3, 1627975207150412L), a(-8936, 13368), "", 2429575373353424L), 2709670241817787L),
               zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.m$$02HvsQoTvlnydRVIW36DOf6IhnOfidT08XwqgDPPCZ2Wtgkecu728WgtTm98aq9fJSSTUWNTNQhmlG5n6sGg1XkvY5K4DiROq,
               true
            );
         }
      } catch (InvalidIdentifierException var4) {
         throw a(var4);
      }

      return new UMzUbts95JkNSxbhWStV8Ed2iBf6xXdhcMJydtC5FzfYzcUNcIIHBKoMpYbgjayJ9s5ljuWZEBJIG3CDBdN8Sc3J6Gbd29oyx(
         a<"é">(
            a<"e">(
               new U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk()
                  .m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
                     a<"é">(var3, "_", ".", 2429575373353424L)
                  )
                  .m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(a(-8931, 31582)),
               2324940648244202L
            ),
            1858142111475973L
         ),
         zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8.m$$02HvsQoTvlnydRVIW36DOf6IhnOfidT08XwqgDPPCZ2Wtgkecu728WgtTm98aq9fJSSTUWNTNQhmlG5n6sGg1XkvY5K4DiROq,
         false
      );
   }

   public static String m$$02u6kNXUpHd2mzS8rKbcczd7l3zJ70nZYjf6aAntsk9k1KHBpP3v6QfSUf2Ewvbw9sHNma4BGV47LPdgToQ2h1pdNyOr4AtHb(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-93, -123, 67, 45, -40, 68, 87, -109, -73, 78, 119, 66, 69, -70, 36, -24, -23};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 17];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      a<"é">(
         ((gl3EfLevy2HeXfmH3nGBAdrJgvseio5Dg5ySK0uWKWMcq2TqrBI7zUspmnI48A87k5xeRsaIk77R8tNALW9TMZhOs90axM5Zf)Type.field_1668).getKeyMap(),
         (BiConsumer<Integer, Key>)(var1x, var2x) -> {
            String var3x = a<"é">(
               a<"é">(a<"é">(a<"é">(var2x, 2523864811583010L), a(-8932, -754), "", 2111947545194056L), ".", "_", 2429575373353424L), 2566059848035518L
            );

            try {
               if (a<"e">(a<"é">(a<"é">(var2, 1962402203320060L), 2566059848035518L), var3x, 1461277551931717L)) {
                  a<"é">(var2, var3x, 1560524026914419L);
               }
            } catch (InvalidIdentifierException var4x) {
               throw a(var4x);
            }
         },
         1737640628457265L
      );

      for (int var3 = 0;
         var3
            < (
               (
                        a(12393, 5616440754579408343L) >>> a(30252, 66450693371610010L) & a(20797, 8288965972572824704L)
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                              & a(25220, 7233413973634832187L)
                     )
                     << a(28688, 6658081822269949348L)
                  | (
                        a(12046, 8543269509109455549L) >>> a(3414, 2296045742911895783L) & a(25220, 7233413973634832187L)
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 >>> a(19057, 8113007500426379206L)
                              & a(25220, 7233413973634832187L)
                     )
                     << a(3414, 2296045742911895783L)
                  | (
                        a(12046, 8543269509109455549L) >>> a(32419, 2774755596297915153L) & a(25220, 7233413973634832187L)
                           ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                                 >>> a(3414, 2296045742911895783L)
                              & a(25220, 7233413973634832187L)
                     )
                     << a(32419, 2774755596297915153L)
                  | a(12046, 8543269509109455549L) & a(25220, 7233413973634832187L)
                     ^ āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁
                           >>> a(28688, 6658081822269949348L)
                        & a(25220, 7233413973634832187L)
            );
         var3++
      ) {
         String var4 = new U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk()
            .m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(var3)
            .m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(a(-8930, 1195));

         try {
            if (a<"e">(a<"é">(var2, 1962402203320060L), var4, 1461277551931717L)) {
               a<"é">(var2, var4, 1560524026914419L);
            }
         } catch (InvalidIdentifierException var5) {
            throw a(var5);
         }
      }

      return a<"é">(var2, 2091170046448162L);
   }
}
