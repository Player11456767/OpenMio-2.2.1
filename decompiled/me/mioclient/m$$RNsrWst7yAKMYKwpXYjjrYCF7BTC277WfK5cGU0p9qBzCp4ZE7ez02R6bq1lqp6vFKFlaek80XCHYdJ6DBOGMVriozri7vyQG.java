package me.mioclient;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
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
import java.util.concurrent.CompletableFuture;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import net.minecraft.util.InvalidIdentifierException;

public class m$$RNsrWst7yAKMYKwpXYjjrYCF7BTC277WfK5cGU0p9qBzCp4ZE7ez02R6bq1lqp6vFKFlaek80XCHYdJ6DBOGMVriozri7vyQG implements ArgumentType {
   public final String[] m$$0a6satRcVmfiZwanl0RgzcMCb0erhZREX3tKsob6XE1D4QKMc68LuPqxPdhcvQymN439ibhFWuDkCK4ezfpJrVIkGLaGWuoTq;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final long[] a;
   public static final Integer[] b;
   public static final Object[] c = new Object[27];
   public static final String[] d = new String[27];

   public m$$RNsrWst7yAKMYKwpXYjjrYCF7BTC277WfK5cGU0p9qBzCp4ZE7ez02R6bq1lqp6vFKFlaek80XCHYdJ6DBOGMVriozri7vyQG(String... var1) {
      this.m$$0a6satRcVmfiZwanl0RgzcMCb0erhZREX3tKsob6XE1D4QKMc68LuPqxPdhcvQymN439ibhFWuDkCK4ezfpJrVIkGLaGWuoTq = var1;
   }

   static {
      a();
      long var4 = 9099680543303931353L;
      long[] var10 = new long[2];
      int var7 = 0;
      String var8;
      int var9 = (var8 = (String).m$$0jT2Le7AFtmAHZzKzjpXztyR2x5890O8gNbVH3gPbv3IayPwjVSaUEUdwJxkoWcGkDSEIasfgDtOafcPHr8JN21lLgwKxGjNP<"LF5EmMXGR2Zn8QFSAxqt",904132142>())
         .length();
      byte var6 = 0;

      do {
         int var10001 = var6;
         var6 += 8;
         byte[] var11 = var8.substring(var10001, var6)
            .getBytes(
               (String).m$$0jT2Le7AFtmAHZzKzjpXztyR2x5890O8gNbVH3gPbv3IayPwjVSaUEUdwJxkoWcGkDSEIasfgDtOafcPHr8JN21lLgwKxGjNP<"BXdf2dIlltoou91J9DBF",1943718377>()
            );
         var10001 = var7++;
         long var10004 = (
               (var11[0] & 255L) << 56
                  | (var11[1] & 255L) << 48
                  | (var11[2] & 255L) << 40
                  | (var11[3] & 255L) << 32
                  | (var11[4] & 255L) << 24
                  | (var11[5] & 255L) << 16
                  | (var11[6] & 255L) << 8
                  | var11[7] & 255L
            )
            ^ var4;
         byte var10003 = -1;
         var10[var10001] = var10004;
      } while (var6 < var9);

      a = var10;
      b = new Integer[2];
      āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a(
         28174, 5725587946638836898L
      );
      long var2 = 8780547658019899798L;
      long var10002 = 6055017756510829445L ^ var2;
      byte var13 = -1;
      long var0 = var10002;
      āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"Ð">(
         var0, 1465885700520578L
      );
   }

   public static Class b(long var0) {
      Class var3 = null;
      int var2 = a(var0);
      Object var4 = c[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(d[var2]);
            c[var2] = var3;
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
      Object var3 = c[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = d[var2];
         int var5 = var4.indexOf(8);
         Class var6 = b(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = b(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = a(var10, var8, var9);
            if (var11 != null) {
               c[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = b(var12[var13], var8, var9);
                  if (var11 != null) {
                     c[var2] = var11;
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
               var10 = b(887310588402432L);
            }
         }
      }
   }

   public static Method d(long var0) {
      int var2 = a(var0);
      Object var3 = c[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = d[var2];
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
               c[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = b(887310588402432L);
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
                     c[var2] = var17;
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
               var21 = b(887310588402432L);
            }
         }
      }
   }

   public static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 193 && var6 != 'd' && var6 != 'P' && var6 != 170) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'D') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 208) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 193) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'd') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'P') {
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
            "me/mioclient/m$$RNsrWst7yAKMYKwpXYjjrYCF7BTC277WfK5cGU0p9qBzCp4ZE7ez02R6bq1lqp6vFKFlaek80XCHYdJ6DBOGMVriozri7vyQG"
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

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
   }

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27309;
      if (b[var3] == null) {
         b[var3] = (int)(a[var3] ^ var1);
      }

      return b[var3];
   }

   public static int a(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (d[var2] != null) {
         return var2;
      } else {
         Object var3 = c[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 42;
               case 1 -> 14;
               case 2 -> 63;
               case 3 -> 37;
               case 4 -> 27;
               case 5 -> 45;
               case 6 -> 50;
               case 7 -> 48;
               case 8 -> 39;
               case 9 -> 40;
               case 10 -> 3;
               case 11 -> 24;
               case 12 -> 25;
               case 13 -> 30;
               case 14 -> 44;
               case 15 -> 9;
               case 16 -> 36;
               case 17 -> 57;
               case 18 -> 60;
               case 19 -> 62;
               case 20 -> 61;
               case 21 -> 7;
               case 22 -> 56;
               case 23 -> 55;
               case 24 -> 29;
               case 25 -> 1;
               case 26 -> 4;
               case 27 -> 31;
               case 28 -> 58;
               case 29 -> 32;
               case 30 -> 15;
               case 31 -> 11;
               case 32 -> 10;
               case 33 -> 6;
               case 34 -> 23;
               case 35 -> 2;
               case 36 -> 33;
               case 37 -> 28;
               case 38 -> 53;
               case 39 -> 12;
               case 40 -> 17;
               case 41 -> 5;
               case 42 -> 19;
               case 43 -> 54;
               case 44 -> 16;
               case 45 -> 59;
               case 46 -> 51;
               case 47 -> 8;
               case 48 -> 22;
               case 49 -> 21;
               case 50 -> 49;
               case 51 -> 46;
               case 52 -> 18;
               case 53 -> 38;
               case 54 -> 43;
               case 55 -> 35;
               case 56 -> 34;
               case 57 -> 47;
               case 58 -> 20;
               case 59 -> 52;
               case 60 -> 41;
               case 61 -> 13;
               case 62 -> 26;
               default -> 0;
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

            d[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static void a() {
      c[0] = "n3|x2Z`:;p5A-;v1:dV$<]<d7\u0006gx\u000e[k>\u000br,GF$\u0017O\u0012CKo\u0016Y2b3\u0004 @2\u0006u\u001ddo=c0\u001c\u0002'\u0019P7\u0005bO\u0013sl\u0001aP0yV\u001f6r\u001atQ#\"#\f]j\u0018#f\tzbd0a6afn*doDkb#]6";
      c[1] = long.class;
      d[1] = "java/lang/Long";
      c[2] = int.class;
      d[2] = "java/lang/Integer";
      c[3] = "\u0018\u000bnQh}\u0018\u000by\rdr\u0002@y\u0013dg\u00051(N2&";
      c[4] = "\blh-\u001d\u0017\u0003cyb`\u000f\u0010dp+";
      c[5] = boolean.class;
      d[5] = "java/lang/Boolean";
      c[6] = "'V\f@er.X\u000f\t&\u007f6P\u0006\u000flt!KO\u001d}z#\\\u0012\u001aar*\u00172\u001boz!J\u0015\u0007gs7{\u0014\u0007dy!K";
      c[7] = "+\u0016(6~)5\u001e2y33/\u0014+%\"9/\u0003p\u0014?11\u001b;#1>-\u0012\u0018\"$)3\u0012";
      c[8] = "\u0017\u0005Mdy\u001b\u0019\f\nl~\u0000T\rG-B:\t\u00124zdC\u0003!(DI?\r\u0010;Pz\u001e\b9 O'6.#Q>'#\u001c+VjW!J\u0010ZxR\u000e9\u0010WSUC\u001f\u001aS;BB\u0018\u0011Rea\u0004L\u0016%BV\u0018\u001b\u0005\b1 ,9(:mZB>\",N]\"\b\t\fsb\u001dM\u0016\u001aXW";
      c[9] = "I#gz9:@-d3z7X%m50<O>$\u0007 'C\"m\u000614N)x";
      c[10] = "Vj\u0013ql\u0001_d\u00108/\fGl\u0019>e\u0007PwP:y\rPu\n6n\u0000F+:&o\u000fXl\u001d\u001cn\u0003Xd\u0010;D\u0016V`\u000e+h\u0001[Q\u0007/d";
      c[11] = "4}\u007f\u0007\u001f\u0000=s|N\\\r%{uH\u0016\u00062`<`\u001f\u0002\"fsK\u001e\n\u0004f`@\u001c\b\u0005wsM\u0017\u001d";
      c[12] = "R\bml 4Y\u0007|#A:R\fxy";
      c[13] = "\u00178r\u0011w*\u001e6qX4'\u0006>x^~,\u0011%1Zb&\u0011'kVu+\u0007y\\Pw(\u00159{lc+\u00006gzb&\u0011'kVu+";
      c[14] = "*\u001244hp4\u001a.{\u0007w2\u0012;&";
      c[15] = "HR[5\u00159=rP:\u0004v\\|[1\u0000,(";
      c[16] = "f\u0001r+ mo\u000fqbc`w\u0007xd)k`\u001c1`5a`\u001ekl\"lv@]p$nq'q@5a`\u001ekl\"lU\u001cps$f`\u001c";
      c[17] = "#'\u0014\u001f:|i.\u000bA\u0005rt5\u0010\u0018i@#vID;\u0017\"u\u001b\rx)u.\u000eA\u0005,%\"\u0002\u0002;{~7N\u007f9.ct\u000f\u0003fz\"'p";
      c[18] = "\u0002Ph=\u00003CXc<\u007fqVMw)\u007f7RYu?\u0000pCNvDFj\u000e]n.BhUO\f\u007fCbMJ2(\u0018w\u00017";
      c[19] = "\nA\u000eTAQMO\b\u001c|Y[]7\u0001\u0019_WG\f\n\u00136\r\u001d\u0006\u001e\u0001\bZF\u0013R|";
      c[20] = ">>t[0\u000foj&1\u0001]qk<\t-.a\u001ap{n+g)1Wb\u000fk\u0011\u0003w6\u0016N\u001bwK\u0018\u0015|>\tV\u0001,8>tR`\u0006]`w\f\u001b\u0017o'\ru3Sk6/h\r\f`\u0004\u000f\u00008-k\u001cqC&\\k\u00106c\u001c*l\u0011.`\u00140Rb*U\u0018>}\u0017?Kg\u000e;\tM\b`\u0006k!.L.\u00149[tRn\u0006b1pP5\u0014\u0000";
      c[21] = "\u0019&\u0000\u0005]\u0013\u0002z\u0000\u000b-\u0019\u0012<\u0016\u001eD\u00192&\u0010\u0003W\u0007\u001e+\u0007d\u0013\u000f\u000b9\u001e\u0015K\u0007\u001a;{";
      c[22] = "\u0005M)O[dBC/\u0007fiDL.\u001b(~EP0\u001af>U\u0013.\u0013X}FP-w";
      c[23] = "'>)\t\ti\u007f68\u000blsc!8\f\u0001Gx01;\u000b~e!!\fl(!,7O]rz&0p\\ax3,\r\n{!tQA\u0005%a,`N\u0001 eL";
      c[24] = "B+|qoy\u0005%z9Re\u0003$p$)b~p#\" c@'x7l\u001eB+|qoy\u0005%z9R";
      c[25] = "\u0018o-Q&KJ.g\u0012]\f\u0016\rk\u0014<\u0016\u001eV}W'\r\u0011&.\u0007&@qm+\u0005/\rO:p\u0010cp";
      c[26] = "\tom\u0010\u0013^N~z\u0013h[Zko2\u0014[VdliS\u001d\\p~W\u0004FI<\u0003";
   }

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public String parse(StringReader var1, int var2) {
      String var3 = a<"D">(var1, 1882003266194271L);

      for (String var7 : this.m$$0a6satRcVmfiZwanl0RgzcMCb0erhZREX3tKsob6XE1D4QKMc68LuPqxPdhcvQymN439ibhFWuDkCK4ezfpJrVIkGLaGWuoTq) {
         try {
            if (var7.equals(var3)) {
               return var7;
            }
         } catch (InvalidIdentifierException var8) {
            throw a(var8);
         }
      }

      throw a<"D">(
         a<"D">(CommandSyntaxException.BUILT_IN_EXCEPTIONS, 1499824043906684L),
         var1,
         a<"Ð">(this.m$$0a6satRcVmfiZwanl0RgzcMCb0erhZREX3tKsob6XE1D4QKMc68LuPqxPdhcvQymN439ibhFWuDkCK4ezfpJrVIkGLaGWuoTq, 1769842934319284L),
         1660293445437887L
      );
   }

   public static String m$$0jT2Le7AFtmAHZzKzjpXztyR2x5890O8gNbVH3gPbv3IayPwjVSaUEUdwJxkoWcGkDSEIasfgDtOafcPHr8JN21lLgwKxGjNP(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-101, 85, -58, 118, 111, -24, 29, 41};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 8];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      String var3 = a<"D">(var2, 1357363193676624L);

      for (String var7 : this.m$$0a6satRcVmfiZwanl0RgzcMCb0erhZREX3tKsob6XE1D4QKMc68LuPqxPdhcvQymN439ibhFWuDkCK4ezfpJrVIkGLaGWuoTq) {
         try {
            if (var7.equals(var3)) {
               a<"D">(var2, var7, 1720972876727622L);
               return a<"D">(var2, 1559398659228322L);
            }
         } catch (InvalidIdentifierException var9) {
            throw a(var9);
         }
      }

      try {
         if (a<"Ð">(
            a<"D">(var2, 1357363193676624L),
            this.m$$0a6satRcVmfiZwanl0RgzcMCb0erhZREX3tKsob6XE1D4QKMc68LuPqxPdhcvQymN439ibhFWuDkCK4ezfpJrVIkGLaGWuoTq[0],
            1236487517374240L
         )) {
            a<"D">(var2, this.m$$0a6satRcVmfiZwanl0RgzcMCb0erhZREX3tKsob6XE1D4QKMc68LuPqxPdhcvQymN439ibhFWuDkCK4ezfpJrVIkGLaGWuoTq[0], 1720972876727622L);
         }
      } catch (InvalidIdentifierException var8) {
         throw a(var8);
      }

      return a<"D">(var2, 1559398659228322L);
   }
}
