package me.mioclient;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import net.minecraft.block.BedBlock;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.InvalidIdentifierException;

public final class m$$MfRTOhBxzbi1CGIejwKs0bpdFpj9DBNoozyoo3I03AveGQj5H4xUXEU9aDe5IOz3hCBH0zoHl1GDDYBIFO2QwsMhqSBG6p6AA {
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final Object[] a = new Object[26];
   public static final String[] b = new String[26];

   public m$$MfRTOhBxzbi1CGIejwKs0bpdFpj9DBNoozyoo3I03AveGQj5H4xUXEU9aDe5IOz3hCBH0zoHl1GDDYBIFO2QwsMhqSBG6p6AA() {
      throw new AssertionError();
   }

   static {
      a();
      long var6 = 3061012305085213218L;
      long var10002 = -4900309642753270079L ^ var6;
      byte var10001 = -1;
      long var4 = var10002;
      āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = (int)var4;
      long var2 = 1846423997751486402L;
      var10002 = 4445255694313330899L ^ var2;
      var10001 = -1;
      long var0 = var10002;
      āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"x">(
         var0, 1304543529437667L
      );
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
               var10 = b(1041698354990936L);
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
               var21 = b(1041698354990936L);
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
               var21 = b(1041698354990936L);
            }
         }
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
            "me/mioclient/m$$MfRTOhBxzbi1CGIejwKs0bpdFpj9DBNoozyoo3I03AveGQj5H4xUXEU9aDe5IOz3hCBH0zoHl1GDDYBIFO2QwsMhqSBG6p6AA"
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

   public static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 's' && var6 != 231 && var6 != 'z' && var6 != 200) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'A') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'x') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 's') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 231) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'z') {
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

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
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
               case 0 -> 59;
               case 1 -> 36;
               case 2 -> 39;
               case 3 -> 9;
               case 4 -> 58;
               case 5 -> 2;
               case 6 -> 35;
               case 7 -> 25;
               case 8 -> 54;
               case 9 -> 27;
               case 10 -> 63;
               case 11 -> 49;
               case 12 -> 60;
               case 13 -> 18;
               case 14 -> 14;
               case 15 -> 7;
               case 16 -> 40;
               case 17 -> 61;
               case 18 -> 38;
               case 19 -> 20;
               case 20 -> 19;
               case 21 -> 16;
               case 22 -> 10;
               case 23 -> 56;
               case 24 -> 50;
               case 25 -> 15;
               case 26 -> 34;
               case 27 -> 8;
               case 28 -> 62;
               case 29 -> 45;
               case 30 -> 6;
               case 31 -> 32;
               case 32 -> 22;
               case 33 -> 4;
               case 34 -> 53;
               case 35 -> 0;
               case 36 -> 47;
               case 37 -> 29;
               case 38 -> 42;
               case 39 -> 5;
               case 40 -> 24;
               case 41 -> 57;
               case 42 -> 52;
               case 43 -> 48;
               case 44 -> 23;
               case 45 -> 43;
               case 46 -> 44;
               case 47 -> 31;
               case 48 -> 11;
               case 49 -> 3;
               case 50 -> 13;
               case 51 -> 30;
               case 52 -> 21;
               case 53 -> 37;
               case 54 -> 51;
               case 55 -> 1;
               case 56 -> 17;
               case 57 -> 26;
               case 58 -> 12;
               case 59 -> 41;
               case 60 -> 46;
               case 61 -> 33;
               case 62 -> 55;
               default -> 28;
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
      a[0] = "\u0012\u001co\u007f\u000fz\u0012\u001cx#\u0003u\bWx=\u0003`\u000f&*f[*";
      a[1] = "\"O30\u001f+\"O$l\u0013$8\u0004$r\u00131?uq&Dp";
      a[2] = boolean.class;
      b[2] = "java/lang/Boolean";
      a[3] = "\u0019H\u001eWj)\u0019H\t\u000bf&\u0003\u0003\t\u0015f3\u0004r[N3w";
      a[4] = ";7d`\u0014\u000f;7s<\u0018\u0000!|s\"\u0018\u0015&\r\"|M^";
      a[5] = "g?ID\u001fXi6\u000eL\u0018C$7C\r\u0017f_(\ta\u0011f>\nRD#Yb2>N\u0001EO(\"s?ABc#e\u001f`:\b\u0015|\u001f\u0004|\u0011QS\u0010a9\u00107\u001b4R>\tWs>qe\rTl\u001d{_\u0013\u0003N7vX/\u0017\u001f!_c\u0014\u0016Z$xkh\u0005]\u001bcob\u001fXBFbn\u0016a\u001b";
      a[6] = long.class;
      b[6] = "java/lang/Long";
      a[7] = int.class;
      b[7] = "java/lang/Integer";
      a[8] = "@wOdez@wX8iuZ<X&i`]M\u0002y;\"";
      a[9] = "\u001au\tl91\u0004}\u0013#^0\u0015f\u001eyx6";
      a[10] = "UB\u001fd\n\bUB\b8\u0006\u0007O\t\b&\u0006\u0012HxZrSS";
      a[11] = "u\u0007\u0005eq\u007fk\u000f\u001f*\u0013cl\u0012";
      a[12] = "Ss_g\b\bSsH;\u0004\u0007I8H%\u0004\u0012NI\u001a{\\R";
      a[13] = "\u00174%ma\u000b\u0017421m\u0004\r\u007f2/m\u0011\n\u000eg{4R";
      a[14] = "<|:n)-7s+!H#<x/{";
      a[15] = "Rd'\b\u0014q\\m`\u0000\u0013j\u0011l-A\u000ekMQb3KFNDS!\nr}vQ\u000f\f]^fK,\ni|3G6\u0018|UkG(6FKK?/KOslS*LWS7\u007f\u0011\u001b)HtfQ\nHF4m\f\u000by\tK|\u0017\u0014Smwh\u000e\u0012ZO7A\u0016KuXF\\\u000f\u0013oJ7f\u0015J";
      a[16] = ";\u000f\u001fU)Wc\u001cG\u0012EKl\u001d=F5W\u0005_\u001aE{D\u007f\u0016\u001dG4+";
      a[17] = "\\)4\f\u0010_\u0002x!\u0001)[\u000e;+\u0002EiS\u007fwT)\u0001\u0019<7[IS\u0007= e";
      a[18] = "\u00033th\u0013*@bq#s\u001d\u000ez-kK1}j\\'9rxlof\u0015~\\`WT5*EE] \t\u0004Fwx^\u0014\u001d\u007f3x#\u0010|UV& N\u0007DdaZ7/\u0000`px*\u0011_kBXB$~`Z&\u0001:\u000f`Va!\u0000ygWy\"\bcY$}\u0017\u0004mvQh\t{]0O\u001aO/O4o|LrO3\u001d'\u0011}M1#'By\u0006\u000b";
      a[19] = "SmEbZ;\u0012)@<&$\u000eoDjJ\u0016^.\u001b<&p\u000f\"D5\u001a~\u0018y\u0014\r";
      a[20] = "i/m/Ral>)PP7s!7<bg0qjn5d3%3hL*}8<P\f;a\u007f?*E<c0P";
      a[21] = "&jFQ]9#{\u0002._o<d\u001cBm9y9D\u0015:{,8E_T=.y{\u0017[l~k\u0001^\\n1\u0004";
      a[22] = "kV\u000b'M@2L\u0014i&[<N\u00190Jin\r@n&\u0005a@\u0007.^X3N\u001bW";
      a[23] = "c\u0003f\u001ck\b1\u001dg\u000bU\t \u0014g\t)\u000f&y#\t1\u00160\u0005{\u001aiQ\\";
      a[24] = "\u001cTA[\u0019eKPXK$;Y\u0005\u007fL@\u0006\u0014i\u001e\\y\u000e\u001ePGG\u001e\u00065s\u0018\u001bU\u0000OiYyig4\u0015\u0016^\u001b3\u0007GZi\u007f\u001e\u0005D\u001eO~\u00188ea\\Y\"\u0018\u0010\u001bE{eL`\u0017[o%(R\u001a~J&+{vny\u000f\u001fBZPJnEiHKF\u00048Y^~Gg\rbI\"B0HV@\u0019G!\f)\u0018L[7LHF\u001dN:u";
      a[25] = "}IX?z|%Z\u0000x\u0016f.P@A\u007f1r\u0019Yqno._<";
   }

   public static boolean m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      ItemStack var0, RegistryEntry var1
   ) {
      Iterator var2 = a<"A">(a<"A">(a<"x">(var0, 1743610114061330L), 1261746924606396L), 1680442621676055L);

      while (a<"A">(var2, 1192589462776362L)) {
         StatusEffectInstance var3 = (StatusEffectInstance)a<"A">(var2, 1771918476436014L);

         try {
            if (a<"A">(var3, 1394609329121258L) == var1) {
               return true;
            }
         } catch (InvalidIdentifierException var4) {
            throw a(var4);
         }
      }

      return false;
   }

   public static boolean m$$O9VdgwS9wXKP3mnKZ1KdZUVz9Vwj3LdbVtkSdiroNC62Xn4MV8zFUlZfcUhSVlBMxXP8Gewc5Zk9ECiiiMcWUuWhslR9gxNVP(Item var0) {
      if (var0 instanceof BlockItem var1) {
         try {
            if (a<"A">(var1, 1566007688933093L) instanceof ShulkerBoxBlock) {
               return true;
            }
         } catch (InvalidIdentifierException var2) {
            throw a(var2);
         }
      }

      return false;
   }

   public static boolean m$$3p7t07HFfQhhPeIzo51Vrab0JGrwd73SFr7EoQwxr1Mfye8wukWbKzL1WDMjaVxhZRFes7nnqRkUFwpugSRswrnx4a7uuTY3T(Item var0, int var1) {
      if (var0 instanceof BlockItem var2) {
         try {
            if (a<"A">(var2, 1566007688933093L) instanceof BedBlock) {
               return true;
            }
         } catch (InvalidIdentifierException var3) {
            throw a(var3);
         }
      }

      return false;
   }

   public static boolean m$$VBwkgcl0rGho4ES7mWprsV2OzLphg9yLQNRYmPzcShJubmrcnxC6FlBD3OHXQSj46PZsrAly6NUrLD5MSMQardKMRD4yJDNDz(ItemStack var0, int var1) {
      return a<"A">(var0, ItemTags.field_42612, 1481605934984498L);
   }

   public static boolean m$$0cBEPKLQ6ab3e3WeUfQruAmLQn3tNYkGsamIWSNohC86wrKuXbylyfyX42FkUVrpNF7Wyrt5ZwJsA75e04SfeymRi5xbu8gbI(ItemStack var0, int var1) {
      return a<"A">(var0, ItemTags.field_42611, 1481605934984498L);
   }

   public static boolean m$$q60MFbe6wdivWp4kRCKnlZZPlYEn3tV4kfyfYvLxmOjTDK7AxLlTtFsQ579mT62x8LKzvOCLsSewKyc0PBtW1vCddwE5OeN7R(ItemStack var0, int var1) {
      return a<"A">(var0, ItemTags.field_42614, 1481605934984498L);
   }

   public static boolean m$$0a6satRcVmfiZwanl0RgzcMCb0erhZREX3tKsob6XE1D4QKMc68LuPqxPdhcvQymN439ibhFWuDkCK4ezfpJrVIkGLaGWuoTq(ItemStack var0, int var1) {
      return a<"A">(var0, DataComponentTypes.field_50075, 1444689320589704L);
   }
}
