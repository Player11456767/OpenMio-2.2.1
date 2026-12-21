package me.mioclient;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.entity.EntityType;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;

public record m$$8FrqvnvW4S9jhEmpOZCknZlgxDULQSLMdnnKwbBMdxbQ4fvblM62n2SIPu6friFzXz0QPYCiUVmiE66RDg3yuFT2rgxEqJJgL() {
   public final int m$$m2TaqJajJ5KKGAOyk19FQ3wbstNDiTiZozB6nSEijzv525GjclYmUsav3BJUG28sUZtNhtIIMask7FPEOAbDiA5bUMcWli8Hm;
   public final EntityType m$$mOTzYDJo8YN3I8mNJYzA8H6zcbPk9vsXcNA6r4EOQcR2vy75px35M460ck7xAGJxZZw9wD6Dq1owYPb4fsPxXDyv5XaH8MPge;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final Object[] a = new Object[9];
   public static final String[] b = new String[9];

   public m$$8FrqvnvW4S9jhEmpOZCknZlgxDULQSLMdnnKwbBMdxbQ4fvblM62n2SIPu6friFzXz0QPYCiUVmiE66RDg3yuFT2rgxEqJJgL(int var1, EntityType var2) {
      this.m$$m2TaqJajJ5KKGAOyk19FQ3wbstNDiTiZozB6nSEijzv525GjclYmUsav3BJUG28sUZtNhtIIMask7FPEOAbDiA5bUMcWli8Hm = var1;
      this.m$$mOTzYDJo8YN3I8mNJYzA8H6zcbPk9vsXcNA6r4EOQcR2vy75px35M460ck7xAGJxZZw9wD6Dq1owYPb4fsPxXDyv5XaH8MPge = var2;
   }

   static {
      a();
      long var6 = 6617181904798945551L;
      long var10002 = -928941936828867784L ^ var6;
      byte var10001 = -1;
      long var4 = var10002;
      āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = (int)var4;
      long var2 = 4785893523316066820L;
      var10002 = 3944639490105868946L ^ var2;
      var10001 = -1;
      long var0 = var10002;
      āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"Ü">(
         var0, 470486796441399L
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
               var10 = b(401259067410272L);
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
               var21 = b(401259067410272L);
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
               var21 = b(401259067410272L);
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
            "me/mioclient/m$$8FrqvnvW4S9jhEmpOZCknZlgxDULQSLMdnnKwbBMdxbQ4fvblM62n2SIPu6friFzXz0QPYCiUVmiE66RDg3yuFT2rgxEqJJgL"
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
         if (var6 != 198 && var6 != 236 && var6 != 226 && var6 != 210) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 245) {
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
            if (var6 == 198) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 236) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 226) {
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
               case 1 -> 46;
               case 2 -> 39;
               case 3 -> 0;
               case 4 -> 5;
               case 5 -> 50;
               case 6 -> 54;
               case 7 -> 36;
               case 8 -> 49;
               case 9 -> 28;
               case 10 -> 58;
               case 11 -> 62;
               case 12 -> 16;
               case 13 -> 60;
               case 14 -> 23;
               case 15 -> 8;
               case 16 -> 51;
               case 17 -> 44;
               case 18 -> 19;
               case 19 -> 14;
               case 20 -> 6;
               case 21 -> 29;
               case 22 -> 56;
               case 23 -> 41;
               case 24 -> 24;
               case 25 -> 21;
               case 26 -> 10;
               case 27 -> 43;
               case 28 -> 48;
               case 29 -> 9;
               case 30 -> 42;
               case 31 -> 11;
               case 32 -> 20;
               case 33 -> 32;
               case 34 -> 52;
               case 35 -> 3;
               case 36 -> 18;
               case 37 -> 34;
               case 38 -> 1;
               case 39 -> 31;
               case 40 -> 17;
               case 41 -> 59;
               case 42 -> 4;
               case 43 -> 61;
               case 44 -> 38;
               case 45 -> 35;
               case 46 -> 40;
               case 47 -> 2;
               case 48 -> 25;
               case 49 -> 7;
               case 50 -> 57;
               case 51 -> 15;
               case 52 -> 26;
               case 53 -> 45;
               case 54 -> 12;
               case 55 -> 30;
               case 56 -> 22;
               case 57 -> 55;
               case 58 -> 27;
               case 59 -> 33;
               case 60 -> 47;
               case 61 -> 13;
               case 62 -> 63;
               default -> 37;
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
      a[0] = "D^Qb\u0004\u001cJW\u0016j\u0003\u0007\u0007V[+\f\"|I\u0011G\n\"\u001dkJb8\u001dAS&h\u001a\u0001lI:U$\u0005a\u0002;C\u0004$\u0019i\rZ\u0004@_pIu\u000b%\u001aq/=/\u0016\u001dhOU%5FlLJ\u0006?|r\u001bh,2{N\u000f9:\u001b@u\u000e|?<H\t\u001d{\u0000'L\u0003\u0007~Y\u0002A\u000f\u000eG\u0000";
      a[1] = long.class;
      b[1] = "java/lang/Long";
      a[2] = int.class;
      b[2] = "java/lang/Integer";
      a[3] = "6G?\u001b\u0004=6G(G\b2,\f(Y\b'+}y\u0003Y`";
      a[4] = "6=FI3M6=Q\u0015?B,vQ\u000b?W+\u0007\u0003Ug\u001d";
      a[5] = "\u0019\n`hMY\u0012\u0005q',W\u0019\u000eu}";
      a[6] = "\u001a\u0002\u0017M@GLG\u0000r|\n\u0001O\u0017JPy\u0011>[8\u0013|\u0017\r\u001a\u0014\u001fX\u001b5(4KA>?\\\beB\f\u001a\"\u0015|{H\u001a_\u0011\u001dQ-D\\Of@\u001f\u0003&6N\u0004\u001b\u0012\u0004+p[\u0010 $CEz\u001b8Z\u0000[\u000b\u001b4\u001d a}\u001c5\u0005#ig\"F\u0001\u0016ei\r3\u0014\b\u001aYK-f\u000bO\\\u001d\u001f\u001b\u0010K\u0000pE_\u0011[Y\u0010\u001eW\u000fA;";
      a[7] = "tJL]<\u0000*J@[M\t#RCX!;w\u0017\u001a\u0001rlt\u0017@F/\f/\u001f^\\M";
      a[8] = "\fKX\r\u0006wRKT\u000bw~[SW\b\u001bL\u000f\u0016\u000eQF\u001b\fPX^L \nBM\u0011w";
   }

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static m$$8FrqvnvW4S9jhEmpOZCknZlgxDULQSLMdnnKwbBMdxbQ4fvblM62n2SIPu6friFzXz0QPYCiUVmiE66RDg3yuFT2rgxEqJJgL m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
      EntitySpawnS2CPacket var0, int var1
   ) {
      return new m$$8FrqvnvW4S9jhEmpOZCknZlgxDULQSLMdnnKwbBMdxbQ4fvblM62n2SIPu6friFzXz0QPYCiUVmiE66RDg3yuFT2rgxEqJJgL(
         a<"õ">(var0, 526821916766594L), a<"õ">(var0, 571081897629377L)
      );
   }

   public int m$$cUw1Gfu22JqlKrPTm5plYd8EyeqPxNQEATXPCSKvsPLOywkjL74BIoX0Ams6t5jZnPsyvVWJlntjrCuaqzk0MxiCz6htRz4jb(int var1) {
      return this.m$$m2TaqJajJ5KKGAOyk19FQ3wbstNDiTiZozB6nSEijzv525GjclYmUsav3BJUG28sUZtNhtIIMask7FPEOAbDiA5bUMcWli8Hm;
   }

   public EntityType m$$aLsa7RYxdl1NPj7YHc44dXteRk8pJpnAT48sSXdrRi41v7AO702gNFa0YxG7VfhIKmbSzQKaqF2YKY855GbWU4Arwfrv3ZpKw(int var1) {
      return this.m$$mOTzYDJo8YN3I8mNJYzA8H6zcbPk9vsXcNA6r4EOQcR2vy75px35M460ck7xAGJxZZw9wD6Dq1owYPb4fsPxXDyv5XaH8MPge;
   }
}
