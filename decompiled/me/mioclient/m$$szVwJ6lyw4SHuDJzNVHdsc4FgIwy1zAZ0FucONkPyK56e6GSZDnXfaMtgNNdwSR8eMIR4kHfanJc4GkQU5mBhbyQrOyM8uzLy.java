package me.mioclient;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import me.mioclient.m..tjFXe97uNc2AC6AdkNJ3RB6mWdEdDPxZwYLOLd785PnWZ7vnsdhG81QEo4IOTpr6394y7SxzldYBwYmKObrDPu2kNgDwI8IaP;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.Entity;
import net.minecraft.fluid.FluidState;
import net.minecraft.util.InvalidIdentifierException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class m$$szVwJ6lyw4SHuDJzNVHdsc4FgIwy1zAZ0FucONkPyK56e6GSZDnXfaMtgNNdwSR8eMIR4kHfanJc4GkQU5mBhbyQrOyM8uzLy {
   public final Vec3d m$$tce9mr4ZBZNu84ZSVuZBEmu09wHhWpu2V9T7KiUQZav2ZtQzVs4voEWTI8aJS2Zz4Din4eb06oSumtMDJMFzLqBrjvNiKWJJU;
   public final Vec3d m$$bZMdpz101Cm1NmgGBylWf8ocotThKSZbpZNKq9jdT9JO4eoVrQd24JDjAY4b07VAXFuw7kf6UzlXl5sZ7xGq732wYfwttO0Hi;
   public final ShapeType m$$iCDFeSaDjD17bRG5DWKR9dip3UXUSnwjyMLfFat8j2znG8ByBzU8gvqBu1Mp6ncFg5JkCgDLf6QwE2S1NrodPpRwipXuMiKAp;
   public final FluidHandling m$$D4y1kd3up3TbSdyRgqJYDSTsuy9TmPD4v3y77vgN9DiDY8lpiKDP3MnisUnxaV3aTTRie77vNq5X1tggUEJBvpjQJzuE4A7W7;
   public final ShapeContext m$$TRdDqBJgjZ1fw9rIVfhStjcPOPjNzy6jg68DukqXu2g24StbWqoO7VTCIgO8JxiARBFlRnv98GgLAhEyYbNiJhiID7o3hu0OB;
   public final tjFXe97uNc2AC6AdkNJ3RB6mWdEdDPxZwYLOLd785PnWZ7vnsdhG81QEo4IOTpr6394y7SxzldYBwYmKObrDPu2kNgDwI8IaP m$$Icx6nYaoUrcMrzryvpZP4JR0S378LAUDNSCUx1RQK8rOhih9nptUdmOrBaShTIY6RTICpDpBYAv6ptDzG8iNHWvdNNBS5QUJ4;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final Object[] a = new Object[21];
   public static final String[] b = new String[21];

   public Vec3d m$$JAgHdHfRZEnw98imjACzHtKCdHwOKXdPVMuPpdcbr3H9Xlge8plO5bnsgBPyURdzCQuvLF2NZMQMd7SyNHabcaVIT7ATRBqeU(int var1) {
      return this.m$$tce9mr4ZBZNu84ZSVuZBEmu09wHhWpu2V9T7KiUQZav2ZtQzVs4voEWTI8aJS2Zz4Din4eb06oSumtMDJMFzLqBrjvNiKWJJU;
   }

   public m$$szVwJ6lyw4SHuDJzNVHdsc4FgIwy1zAZ0FucONkPyK56e6GSZDnXfaMtgNNdwSR8eMIR4kHfanJc4GkQU5mBhbyQrOyM8uzLy(
      Vec3d var1,
      Vec3d var2,
      ShapeType var3,
      FluidHandling var4,
      Entity var5,
      tjFXe97uNc2AC6AdkNJ3RB6mWdEdDPxZwYLOLd785PnWZ7vnsdhG81QEo4IOTpr6394y7SxzldYBwYmKObrDPu2kNgDwI8IaP var6
   ) {
      this.m$$tce9mr4ZBZNu84ZSVuZBEmu09wHhWpu2V9T7KiUQZav2ZtQzVs4voEWTI8aJS2Zz4Din4eb06oSumtMDJMFzLqBrjvNiKWJJU = var1;
      this.m$$bZMdpz101Cm1NmgGBylWf8ocotThKSZbpZNKq9jdT9JO4eoVrQd24JDjAY4b07VAXFuw7kf6UzlXl5sZ7xGq732wYfwttO0Hi = var2;
      this.m$$iCDFeSaDjD17bRG5DWKR9dip3UXUSnwjyMLfFat8j2znG8ByBzU8gvqBu1Mp6ncFg5JkCgDLf6QwE2S1NrodPpRwipXuMiKAp = var3;
      this.m$$D4y1kd3up3TbSdyRgqJYDSTsuy9TmPD4v3y77vgN9DiDY8lpiKDP3MnisUnxaV3aTTRie77vNq5X1tggUEJBvpjQJzuE4A7W7 = var4;
      this.m$$TRdDqBJgjZ1fw9rIVfhStjcPOPjNzy6jg68DukqXu2g24StbWqoO7VTCIgO8JxiARBFlRnv98GgLAhEyYbNiJhiID7o3hu0OB = a<"Y">(var5, 1204596833100136L);
      this.m$$Icx6nYaoUrcMrzryvpZP4JR0S378LAUDNSCUx1RQK8rOhih9nptUdmOrBaShTIY6RTICpDpBYAv6ptDzG8iNHWvdNNBS5QUJ4 = var6;
   }

   static {
      a();
      long var6 = 4306114973573523568L;
      long var10002 = 8279854635118923046L ^ var6;
      byte var10001 = -1;
      long var4 = var10002;
      āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = (int)var4;
      long var2 = 4185022123504400977L;
      var10002 = 4700741657957546567L ^ var2;
      var10001 = -1;
      long var0 = var10002;
      āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"Y">(
         var0, 1111938549396478L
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
               var10 = b(990606206671106L);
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
               var21 = b(990606206671106L);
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
               var21 = b(990606206671106L);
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
            "me/mioclient/m$$szVwJ6lyw4SHuDJzNVHdsc4FgIwy1zAZ0FucONkPyK56e6GSZDnXfaMtgNNdwSR8eMIR4kHfanJc4GkQU5mBhbyQrOyM8uzLy"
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
         if (var6 != 'P' && var6 != 203 && var6 != 'm' && var6 != 'e') {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'p') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'Y') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'P') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 203) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'm') {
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
               case 0 -> 40;
               case 1 -> 22;
               case 2 -> 17;
               case 3 -> 29;
               case 4 -> 14;
               case 5 -> 1;
               case 6 -> 5;
               case 7 -> 37;
               case 8 -> 27;
               case 9 -> 56;
               case 10 -> 54;
               case 11 -> 35;
               case 12 -> 10;
               case 13 -> 41;
               case 14 -> 13;
               case 15 -> 43;
               case 16 -> 50;
               case 17 -> 26;
               case 18 -> 30;
               case 19 -> 38;
               case 20 -> 19;
               case 21 -> 59;
               case 22 -> 33;
               case 23 -> 16;
               case 24 -> 46;
               case 25 -> 8;
               case 26 -> 9;
               case 27 -> 60;
               case 28 -> 2;
               case 29 -> 36;
               case 30 -> 31;
               case 31 -> 24;
               case 32 -> 7;
               case 33 -> 52;
               case 34 -> 25;
               case 35 -> 3;
               case 36 -> 20;
               case 37 -> 44;
               case 38 -> 55;
               case 39 -> 45;
               case 40 -> 11;
               case 41 -> 58;
               case 42 -> 49;
               case 43 -> 48;
               case 44 -> 63;
               case 45 -> 62;
               case 46 -> 0;
               case 47 -> 34;
               case 48 -> 28;
               case 49 -> 12;
               case 50 -> 42;
               case 51 -> 32;
               case 52 -> 18;
               case 53 -> 6;
               case 54 -> 51;
               case 55 -> 47;
               case 56 -> 39;
               case 57 -> 4;
               case 58 -> 53;
               case 59 -> 21;
               case 60 -> 61;
               case 61 -> 57;
               case 62 -> 23;
               default -> 15;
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
      a[0] = ",Wr\\=F,We\u00001I6\u001ce\u001e1\\1m5Ke\u0016fQj\u0013#\\\u001d\u0001?D`";
      a[1] = "\u0004\u007f/RW\u0010\u0004\u007f8\u000e[\u001f\u001e48\u0010[\n\u0019EiJ\u0002I";
      a[2] = ">B5\tK~>B\"UGq$\t\"KGd#xp\u001e\u0014%";
      a[3] = "ul?]\u0005)ul(\u0001\t&o'(\u001f\t3hVy@[x";
      a[4] = "\tGkA\u0000\u0001\tG|\u001d\f\u000e\u0013\f|\u0003\f\u001b\u0014},X_^";
      a[5] = "x'Q\u0010nJx'FLbEblFRbPe\u001d\u0017\b6";
      a[6] = "\"i,+TP\"i;wX_8\";iXJ?Sk3\b\t";
      a[7] = "8\\^Ns~8\\I\u0012\u007fq\"\u0017I\f\u007fd%f\u0018U'";
      a[8] = "Hw\u0002\fXFHw\u0015PTIR<\u0015NT\\UME\u001b\u0000\u0016\u0002q\u001aCF\\y B\u0010";
      a[9] = boolean.class;
      b[9] = "java/lang/Boolean";
      a[10] = "\u0004|f&\u0004_\u0004|qz\bP\u001e7qd\bE\u0019F#:P\u0001";
      a[11] = "\u0011\u007f\u0004c-w\u001fvCk*lRw\u000e*%I)hDF#IHJ\u001fc\u0011v\u0014rsi3j9hoT\rn4#nB-OLHX[-+\nQ\u001ct\"NOPz<\u0006}HI\u001aT\f^\u0013M\u0019K/T)SNi\u0005Y.oZ8\u0013p\u0015T[}\u0016W\u001d(Hz)L\u0019\"R\u007fpi\u0014.[F)";
      a[12] = long.class;
      b[12] = "java/lang/Long";
      a[13] = int.class;
      b[13] = "java/lang/Integer";
      a[14] = "\u0000bRkP\"\u000bmC$1,\u0000fG~";
      a[15] = "\u001boV A.Xk\u0001/\"\u0017\u0015a\f8\u001a;fq}thxcwN5DtG{v\u0007d ^^|sX\u000e]lY\rE\u0017d(YpAvNM\u0007s\u001f\r_\u007f@\tf%\u001b{Q+{\u001bDpc\u000b\u0013.e{{uP0\u0014{w2p\nb|v*s\u0002xB\u0005.F\u000evmp;XqF+nI\u0012+_b\u00000C$\u001a~<xK+\u0014n\u0001,C*D\u0010";
      a[16] = "C:=*\u0007\u001a\u0000gk2}\u0012\u0013zg0\u0011 G>8l}L\u0003?>7\u000f\u0015\u001etcW";
      a[17] = "k$-\u0005\u001b%l`5\t #=b0SL\u0011i i\u0005\u001dFo}2F_#?d=Y }jca\u000fCz.{m4";
      a[18] = "pStg\u0011jw\u0018-[FuecwkXgv\ru5\u0014~\u0019Z/2F%(\u000076N\u0018#\u000fsa\u0016!w\u0001*5)##\u001e\u007f`J$g\u0006s[\u0012e Z.)Kxk\u0007N";
      a[19] = "\u0003?#8Q:U\"0/,>R$\"3@\f\u0006g}k\u0012[\u00069+;\u0011j\\!/3,aSexk\u00155]<,T\u0017&\u0006a\"&N;M<B";
      a[20] = "5\u0005^MA\u0011`YK\u001cp\ffFNA\u001c>2\u0005\u0011\u001bIi7]OJ\r\ba@\\]pWt\\H\u001bMY3UC&";
   }

   public VoxelShape m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      BlockState var1, BlockView var2, BlockPos var3
   ) {
      return a<"p">(
         this.m$$iCDFeSaDjD17bRG5DWKR9dip3UXUSnwjyMLfFat8j2znG8ByBzU8gvqBu1Mp6ncFg5JkCgDLf6QwE2S1NrodPpRwipXuMiKAp,
         var1,
         var2,
         var3,
         this.m$$TRdDqBJgjZ1fw9rIVfhStjcPOPjNzy6jg68DukqXu2g24StbWqoO7VTCIgO8JxiARBFlRnv98GgLAhEyYbNiJhiID7o3hu0OB,
         1302815686759963L
      );
   }

   public VoxelShape m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      FluidState var1, BlockView var2, BlockPos var3
   ) {
      try {
         if (a<"p">(this.m$$D4y1kd3up3TbSdyRgqJYDSTsuy9TmPD4v3y77vgN9DiDY8lpiKDP3MnisUnxaV3aTTRie77vNq5X1tggUEJBvpjQJzuE4A7W7, var1, 1429516327845090L)) {
            return a<"p">(var1, var2, var3, 1375452507727354L);
         }
      } catch (InvalidIdentifierException var4) {
         throw a(var4);
      }

      return a<"Y">(1193019898499114L);
   }

   public tjFXe97uNc2AC6AdkNJ3RB6mWdEdDPxZwYLOLd785PnWZ7vnsdhG81QEo4IOTpr6394y7SxzldYBwYmKObrDPu2kNgDwI8IaP m$$DaFrz7M06Li3nKNdHAxk2aJ3mflTG9aopnEOcqyRkHww4linmdgaICXeaqGjlUcaAGxYRlFOXq9Cr2VWh8MR1f62ltVDPlJao(
      int var1
   ) {
      return this.m$$Icx6nYaoUrcMrzryvpZP4JR0S378LAUDNSCUx1RQK8rOhih9nptUdmOrBaShTIY6RTICpDpBYAv6ptDzG8iNHWvdNNBS5QUJ4;
   }

   public ShapeType m$$0bwHdhCPRHqOnA7dN0SCBzR8LTRF26jYUHAxj8PaN5OntNbM7tvOlAybfhowZDd66IH3DFlckdLyH9KjlACVKP7GiOlI7DN3x(int var1) {
      return this.m$$iCDFeSaDjD17bRG5DWKR9dip3UXUSnwjyMLfFat8j2znG8ByBzU8gvqBu1Mp6ncFg5JkCgDLf6QwE2S1NrodPpRwipXuMiKAp;
   }

   public ShapeContext m$$IDJdzdutLn2LuqstCbtEAlvnPrEIDBcLlzxfqnbJWjOhM5DOS5OppWe6Pk5CC8WWlOy1BUAVE8lRt1UpYxyEklX28BJLrLzwu(int var1) {
      return this.m$$TRdDqBJgjZ1fw9rIVfhStjcPOPjNzy6jg68DukqXu2g24StbWqoO7VTCIgO8JxiARBFlRnv98GgLAhEyYbNiJhiID7o3hu0OB;
   }

   public FluidHandling m$$dhMEPreXgCyCN8MEA2vaCuz99uMEwVZM6WpmsmXihq4dTelfK2k1WYuYpuBPcpn0hOx7IYFgXJMOrcxRsZuK5nPoT9aEarGMs(int var1) {
      return this.m$$D4y1kd3up3TbSdyRgqJYDSTsuy9TmPD4v3y77vgN9DiDY8lpiKDP3MnisUnxaV3aTTRie77vNq5X1tggUEJBvpjQJzuE4A7W7;
   }

   public Vec3d m$$ObdBgOHaucDVfU74F3iAZZOID0iNGhqyNAFcoIEmkuEhRouZLO8BktQe8mpVIkULW00tna2KYcJrXgPefovjpZMB7PWoY3kOS(int var1) {
      return this.m$$bZMdpz101Cm1NmgGBylWf8ocotThKSZbpZNKq9jdT9JO4eoVrQd24JDjAY4b07VAXFuw7kf6UzlXl5sZ7xGq732wYfwttO0Hi;
   }
}
