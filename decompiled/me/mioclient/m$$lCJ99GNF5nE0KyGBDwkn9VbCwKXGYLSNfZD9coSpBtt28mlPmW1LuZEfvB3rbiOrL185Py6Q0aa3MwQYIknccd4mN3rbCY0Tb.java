package me.mioclient;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;

public class m$$lCJ99GNF5nE0KyGBDwkn9VbCwKXGYLSNfZD9coSpBtt28mlPmW1LuZEfvB3rbiOrL185Py6Q0aa3MwQYIknccd4mN3rbCY0Tb extends LiteralArgumentBuilder {
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final Object[] a = new Object[28];
   public static final String[] b = new String[28];

   public m$$lCJ99GNF5nE0KyGBDwkn9VbCwKXGYLSNfZD9coSpBtt28mlPmW1LuZEfvB3rbiOrL185Py6Q0aa3MwQYIknccd4mN3rbCY0Tb(String var1) {
      super(var1);
   }

   static {
      a();
      long var6 = 645519391634703548L;
      long var10002 = -3313377394567942878L ^ var6;
      byte var10001 = -1;
      long var4 = var10002;
      āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = (int)var4;
      long var2 = 2490224469004391241L;
      var10002 = 4264404851375426138L ^ var2;
      var10001 = -1;
      long var0 = var10002;
      āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"Ú">(
         var0, 1661975740945770L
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
               var10 = b(576835639648122L);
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
               var21 = b(576835639648122L);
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
               var21 = b(576835639648122L);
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
         if (var6 != 'u' && var6 != 'Z' && var6 != 211 && var6 != 'N') {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'T') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 218) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'u') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'Z') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 211) {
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
               case 0 -> 53;
               case 1 -> 4;
               case 2 -> 46;
               case 3 -> 9;
               case 4 -> 45;
               case 5 -> 18;
               case 6 -> 10;
               case 7 -> 39;
               case 8 -> 25;
               case 9 -> 40;
               case 10 -> 32;
               case 11 -> 48;
               case 12 -> 24;
               case 13 -> 2;
               case 14 -> 12;
               case 15 -> 60;
               case 16 -> 55;
               case 17 -> 35;
               case 18 -> 3;
               case 19 -> 33;
               case 20 -> 1;
               case 21 -> 37;
               case 22 -> 8;
               case 23 -> 56;
               case 24 -> 17;
               case 25 -> 54;
               case 26 -> 19;
               case 27 -> 36;
               case 28 -> 11;
               case 29 -> 38;
               case 30 -> 20;
               case 31 -> 7;
               case 32 -> 61;
               case 33 -> 15;
               case 34 -> 34;
               case 35 -> 62;
               case 36 -> 51;
               case 37 -> 49;
               case 38 -> 14;
               case 39 -> 50;
               case 40 -> 27;
               case 41 -> 22;
               case 42 -> 28;
               case 43 -> 30;
               case 44 -> 47;
               case 45 -> 29;
               case 46 -> 31;
               case 47 -> 26;
               case 48 -> 23;
               case 49 -> 63;
               case 50 -> 44;
               case 51 -> 6;
               case 52 -> 43;
               case 53 -> 59;
               case 54 -> 41;
               case 55 -> 21;
               case 56 -> 13;
               case 57 -> 5;
               case 58 -> 42;
               case 59 -> 0;
               case 60 -> 52;
               case 61 -> 16;
               case 62 -> 58;
               default -> 57;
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
            "me/mioclient/m$$lCJ99GNF5nE0KyGBDwkn9VbCwKXGYLSNfZD9coSpBtt28mlPmW1LuZEfvB3rbiOrL185Py6Q0aa3MwQYIknccd4mN3rbCY0Tb"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static void a() {
      a[0] = "C\u0012\bUnV]\u001a\u0012\u001a\tWL\u0001\u001f@/Q";
      a[1] = boolean.class;
      b[1] = "java/lang/Boolean";
      a[2] = "b\u0000i8/\u0010|\bswB\nd\rz:u\fg\u000f";
      a[3] = "d\u0003\u000eDZgm\r\r\r\u0019ju\u0005\u0004\u000bSab\u001eM\u001eEmbB/\u0003Cmu\r\u000f)Xej\r\r\u000eygc\t";
      a[4] = ")\u001et\u001f\u0019S \u0010wVZ^8\u0018~P\u0010U/\u00037E\u0006Y/_Z^\u0019Q+\u001f}\u007f\u001bX/";
      a[5] = void.class;
      b[5] = "java/lang/Void";
      a[6] = "\u0000F\u0007\u0014%\u0005\u000eO@\u001c\"\u001eCN\r] )'\u001a\u0010>\u0002,XMlI\u0007\u0013*am\u000e'\u0004TuK:;!5dp5\u001f$\u000bym@/\u0005>Sk\r8XUNE)!=\\o\\#\t\f\u001ba\u001a\u000b.\u0003\"QeHt_=Z\u001f(|\u000b\f\u0010d\u000e\u001d3$HG\u001a/\u000eYNgJ>\b.z\u0019-.";
      a[7] = "BN\u001cc\u0011}K@\u001f*RpSH\u0016,\u0018{DS_\u001f\u0019vHS\u0014.\b_NE\u0018+\u0015wS";
      a[8] = "afdj\u001b\u001djiu%z\u0013abq\u007f";
      a[9] = "T\u007fiQ\u0001u_px\u001e|mLwqW";
      a[10] = ";\u00144-\u0010m2\u001a7dS`*\u0012>b\u0019k=\tw@\u0012o5\u001a7g";
      a[11] = "e%\r\u0007P,{-\u0017H\u0018,a'\u000f\u000f\u00117!\u0014\t\u0003\u001a0l%\u000f\u0003";
      a[12] = "naE\"\u001fz`h\u0002*\u0018a-iOk\u0017DVv\u0005\u0007\u0011D7T^\"#{kl2(\u0001gFv.\u0015?cK=/\u0003\u001fB3V\u0019\u001a\u001f&uO]5\u0010C0N;}4p7W[\u0015>SlSX\n\u001dYVM\u000f(7TQq\u001by!}jJ\u001a<$Zb6\t;\u001bAf<\u0013>Bdk0\u001a\u0007\u001b";
      a[13] = long.class;
      b[13] = "java/lang/Long";
      a[14] = int.class;
      b[14] = "java/lang/Integer";
      a[15] = "*?]\u0005r;,'\u000b`\u007fn6\u001cY\u0010c\u0007teS\u0003/{<!S\u0010\u001f";
      a[16] = "\u0001\u001d>\b>v\u0006\u0014e\u0013\u0000.D\u0010%\u0004|(B}8\bi*UA>\u0010?O";
      a[17] = "\u0007\u0012~3\u0007\u0012[\u0014%87DQ\u001e\r4VIQr|(]U\r\u0018#/U\u0010=I\";X\u0010\u0000\u0010xeE-";
      a[18] = "[0\u0017\u0018=V\u001a \r\bCI\n 1\u000b/G\u001d1\u0000\u001a\u0006A\u000b=\u0005\u0007.\\gaR\u001c=I\nbPY#&";
      a[19] = "p6\u0012OL\u00131&\b_2\u00027\u0014\tKQcue\tR\u0002\u001f=!\tA2";
      a[20] = "J0lx?\u0010L(:\u001d4A])\u0005 5C\\0xpiNPU";
      a[21] = "\u000b@\u00178\u0004?JP\r(z ZP/'\u0006\"ME\u000fFD)G^\u001a<\u0013-\b^k";
      a[22] = "86XdV@y&Bt(_i&o}MUm<H\u001a\u0017_47JhFSx&$";
      a[23] = "T\u0003lI]\u001d\u0002\u001ajQ-3U\u00100Z\u0015\u001f&\u0000A\u0016g\\#\u0006rWKP\u0007\nJek\u0004\u001e/@\u0011W*\u001d\u001deoJ3$Ye\u0012NR\u000e<;\u0011\u0010)\u001f\u000e|ki\u0001[\nmIt?\u0004\u0001_i\u001c\n%\nG\u0017_\u0014T\nKP\u007f.\"\rJH|&839LI*6\u001cLYWU\u0006ZR+\u001c\u0001\u001b\u0000xFCU\u000f^\u0000BG\u0014\u001bP:W\u0010\u000e\u001aa";
      a[24] = "\u0006t>2\u0017\u001aGd$\"i\u0005Wd\u0018!\u0010\u0017[b/)\u0004\fF\u0018}>VUK$z!\r\u000b:";
      a[25] = "\\>{pC=\u001d.a`='\u001d3cb=w\u0000j`>\u0002+\u00061k\u000e";
      a[26] = "\u0017\u000fgp\u0006\u0001V\u001f}`x\u001eF\u001fRt\u0017\fN\u000e}r\u0003q\u0012\u0003zkFH\u0015\n!px";
      a[27] = "y\u0015Y\u0017\u001am8\u0005C\u0007dr(\u0005\u007f\u0004\b|?\u0014N\u0015d'9\u0013]Y\u000ex>\u001b\u0018i";
   }

   public LiteralCommandNode build() {
      m$$lCJ99GNF5nE0KyGBDwkn9VbCwKXGYLSNfZD9coSpBtt28mlPmW1LuZEfvB3rbiOrL185Py6Q0aa3MwQYIknccd4mN3rbCY0Tb$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8 var1 = new m$$lCJ99GNF5nE0KyGBDwkn9VbCwKXGYLSNfZD9coSpBtt28mlPmW1LuZEfvB3rbiOrL185Py6Q0aa3MwQYIknccd4mN3rbCY0Tb$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
         a<"T">(this, 1481822559098110L),
         a<"T">(this, 1550624880848629L),
         a<"T">(this, 1704078110586219L),
         a<"T">(this, 1951010733454869L),
         a<"T">(this, 1306420320481476L),
         a<"T">(this, 1352766749401201L)
      );
      Iterator var2 = a<"T">(a<"T">(this, 1893430532327320L), 1159683310295022L);

      while (a<"T">(var2, 1089437685470756L)) {
         CommandNode var3 = (CommandNode)a<"T">(var2, 1419025912480850L);
         a<"T">(var1, var3, 1212425210654790L);
      }

      return var1;
   }
}
