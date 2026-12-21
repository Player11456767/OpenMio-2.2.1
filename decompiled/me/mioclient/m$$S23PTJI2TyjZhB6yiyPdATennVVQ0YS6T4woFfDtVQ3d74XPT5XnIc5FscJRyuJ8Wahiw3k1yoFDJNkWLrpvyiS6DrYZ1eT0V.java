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
import java.util.Set;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import net.minecraft.resource.InputSupplier;
import net.minecraft.resource.ResourcePack;
import net.minecraft.resource.ResourcePackInfo;
import net.minecraft.resource.ResourcePackSource;
import net.minecraft.resource.ResourceType;
import net.minecraft.resource.ResourcePack.ResultConsumer;
import net.minecraft.resource.metadata.ResourceMetadataSerializer;
import net.minecraft.util.Identifier;

public class m$$S23PTJI2TyjZhB6yiyPdATennVVQ0YS6T4woFfDtVQ3d74XPT5XnIc5FscJRyuJ8Wahiw3k1yoFDJNkWLrpvyiS6DrYZ1eT0V implements ResourcePack {
   public ResourcePackInfo m$$qy9qOtq6iaecUp9VtmGzGcpFKzykcXKQGQN7cgX3ftlQg8KOwhOZuGgajkStA6DMQDO0LTthWA8ejT8on8yaW48JDyWWCVG2H = new ResourcePackInfo(
      a(-28368, -30727), a<"Ù">(a(-28367, -6036), 742259034279770L), ResourcePackSource.field_25348, a<"Ù">(667042005724721L)
   );
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] a;
   public static final String[] b;
   public static final Object[] c = new Object[11];
   public static final String[] d = new String[11];

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      a();
      String[] var13 = new String[2];
      int var11 = 0;
      String var10;
      int var12 = (var10 = (String).m$$v0EaqSd0PqDViqaaR0Njy0FCWVSr8nybsZQXniFiLwDsr7Kow37sx0MdLs3SmcAwwhTC8Kt9cU5kMDJhRxrelIXmK8OATbOC2<"61MiJEhMiuVLtFmqO2gh",842577271>())
         .length();
      char var9 = 3;
      int var8 = -1;

      while (true) {
         char[] var10002;
         label38: {
            char[] var10003 = var10.substring(++var8, var8 + var9).toCharArray();
            int var10004 = var10003.length;
            int var14 = 0;
            byte var25 = 82;
            var10002 = var10003;
            int var16 = var10004;
            byte var28;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var28 = 82;
               var10006 = var14;
            } else {
               var25 = 82;
               var16 = var10004;
               if (var10004 <= var14) {
                  break label38;
               }

               var10005 = var10003;
               var28 = 82;
               var10006 = var14;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var28 ^ switch (var14 % 7) {
                  case 0 -> 81;
                  case 1 -> 107;
                  case 2 -> 65;
                  case 3 -> 52;
                  case 4 -> 46;
                  case 5 -> 26;
                  default -> 12;
               });
               var14++;
               if (var25 == 0) {
                  var10006 = var25;
                  var10005 = var10002;
                  var28 = var25;
               } else {
                  if (var16 <= var14) {
                     break;
                  }

                  var10005 = var10002;
                  var28 = var25;
                  var10006 = var14;
               }
            }
         }

         String var27 = new String(var10002).intern();
         byte var18 = -1;
         var13[var11++] = var27;
         if ((var8 += var9) >= var12) {
            a = var13;
            b = new String[2];
            long var6 = 1636830667703738602L;
            long var23 = -1068415592476429701L ^ var6;
            var18 = -1;
            long var4 = var23;
            āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = (int)var4;
            long var2 = 4317883766379535984L;
            long var24 = 2350507187500915215L ^ var2;
            var18 = -1;
            long var0 = var24;
            āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"Ù">(
               var0, 631897719140962L
            );
            return;
         }

         var9 = var10.charAt(var8);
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
               var10 = b(534246300157058L);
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
               var21 = b(534246300157058L);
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
               var21 = b(534246300157058L);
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
               case 0 -> 17;
               case 1 -> 4;
               case 2 -> 15;
               case 3 -> 47;
               case 4 -> 28;
               case 5 -> 59;
               case 6 -> 25;
               case 7 -> 42;
               case 8 -> 31;
               case 9 -> 63;
               case 10 -> 53;
               case 11 -> 50;
               case 12 -> 37;
               case 13 -> 36;
               case 14 -> 44;
               case 15 -> 55;
               case 16 -> 10;
               case 17 -> 45;
               case 18 -> 20;
               case 19 -> 24;
               case 20 -> 3;
               case 21 -> 8;
               case 22 -> 52;
               case 23 -> 56;
               case 24 -> 2;
               case 25 -> 18;
               case 26 -> 62;
               case 27 -> 22;
               case 28 -> 5;
               case 29 -> 12;
               case 30 -> 49;
               case 31 -> 39;
               case 32 -> 16;
               case 33 -> 40;
               case 34 -> 9;
               case 35 -> 58;
               case 36 -> 7;
               case 37 -> 41;
               case 38 -> 48;
               case 39 -> 35;
               case 40 -> 1;
               case 41 -> 6;
               case 42 -> 11;
               case 43 -> 34;
               case 44 -> 46;
               case 45 -> 54;
               case 46 -> 26;
               case 47 -> 57;
               case 48 -> 23;
               case 49 -> 51;
               case 50 -> 14;
               case 51 -> 43;
               case 52 -> 13;
               case 53 -> 38;
               case 54 -> 60;
               case 55 -> 0;
               case 56 -> 27;
               case 57 -> 29;
               case 58 -> 30;
               case 59 -> 33;
               case 60 -> 21;
               case 61 -> 61;
               case 62 -> 19;
               default -> 32;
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

   public static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 162 && var6 != 222 && var6 != 's' && var6 != 238) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 210) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 217) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 162) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 222) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 's') {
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

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static void a() {
      c[0] = "D8\u001bD\u0018[J1\\L\u001f@\u00070\u0011\r\u0010e|/[a\u0016e\u001d\r\u0000D$ZA5lN\u0006Fl/ps8Badqe\u0018c\u0019\u000fG|\u0018\u0007_\u0016\u0003S\u0017b\u001a\u0017e\u001b3Q\u001d\u000e\u0005s9rF\n\u0006l\u001ax|\u0014QN0u{(E\u001f&\\@\u0013DZ#{HoW]\u001c`LeMXEEAiDa\u001c";
      c[1] = long.class;
      d[1] = "java/lang/Long";
      c[2] = int.class;
      d[2] = "java/lang/Integer";
      c[3] = "\u001c\u0007mk9\u0007\u0002\u000fw$X\u0002\u0002\u000ftdv\u001e";
      c[4] = "sK\u001dG#;sK\n\u001b/4i\u0000\n\u0005/!nq[\\xc";
      c[5] = "\u000fi*lL\u000f\u0004f;#1\u0017\u0017a2j";
      c[6] = "\u0014G\bdP\u0002\u0014G\u001f8\\\r\u000e\f\u001f&\\\u0018\t}Ix\b[";
      c[7] = "uP\\HB\t~_M\u0007#\u0007uTI]";
      c[8] = "rm1dKExv9\u0016{\u0012f#x.WavR4\\\u0014dpaup\u0018@|YGPLYYS3lbZkvMq{c/v0u\u001aIJ(3+aXxoIRI\u001c|~kOwCwLK'Bb|T5d\\\u0013|XrDfe{YjGn\u007fE*nrbqj_{l\u001dA,A\t/IM/kplD\u001bv\u00130f^\u0012ntdnZN\u0017";
      c[9] = "/c`\n\u0017\u0015~hbN,\u001cpu\"\u0005,K{3 OH\u001ap1dt";
      c[10] = "S?I+h7\u001b'\u001b>\u00154\u0004=G)y\u0006Uz\u001bq-QU{Kts4\u0012=_4\u0015m\u0007#\u0016!.)\u000f\"]N";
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
            "me/mioclient/m$$S23PTJI2TyjZhB6yiyPdATennVVQ0YS6T4woFfDtVQ3d74XPT5XnIc5FscJRyuJ8Wahiw3k1yoFDJNkWLrpvyiS6DrYZ1eT0V"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static String a(int var0, int var1) {
      int var2 = (var0 ^ -28367) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 9;
            case 1 -> 146;
            case 2 -> 31;
            case 3 -> 137;
            case 4 -> 23;
            case 5 -> 218;
            case 6 -> 143;
            case 7 -> 51;
            case 8 -> 97;
            case 9 -> 222;
            case 10 -> 6;
            case 11 -> 3;
            case 12 -> 86;
            case 13 -> 134;
            case 14 -> 50;
            case 15 -> 187;
            case 16 -> 212;
            case 17 -> 166;
            case 18 -> 205;
            case 19 -> 113;
            case 20 -> 177;
            case 21 -> 217;
            case 22 -> 208;
            case 23 -> 122;
            case 24 -> 64;
            case 25 -> 164;
            case 26 -> 80;
            case 27 -> 157;
            case 28 -> 161;
            case 29 -> 232;
            case 30 -> 120;
            case 31 -> 138;
            case 32 -> 171;
            case 33 -> 77;
            case 34 -> 26;
            case 35 -> 19;
            case 36 -> 129;
            case 37 -> 114;
            case 38 -> 158;
            case 39 -> 117;
            case 40 -> 124;
            case 41 -> 236;
            case 42 -> 102;
            case 43 -> 17;
            case 44 -> 175;
            case 45 -> 35;
            case 46 -> 162;
            case 47 -> 255;
            case 48 -> 65;
            case 49 -> 55;
            case 50 -> 244;
            case 51 -> 60;
            case 52 -> 42;
            case 53 -> 203;
            case 54 -> 251;
            case 55 -> 87;
            case 56 -> 148;
            case 57 -> 141;
            case 58 -> 170;
            case 59 -> 249;
            case 60 -> 33;
            case 61 -> 89;
            case 62 -> 37;
            case 63 -> 44;
            case 64 -> 36;
            case 65 -> 163;
            case 66 -> 69;
            case 67 -> 172;
            case 68 -> 186;
            case 69 -> 182;
            case 70 -> 230;
            case 71 -> 135;
            case 72 -> 179;
            case 73 -> 151;
            case 74 -> 195;
            case 75 -> 106;
            case 76 -> 93;
            case 77 -> 133;
            case 78 -> 248;
            case 79 -> 204;
            case 80 -> 38;
            case 81 -> 13;
            case 82 -> 216;
            case 83 -> 83;
            case 84 -> 181;
            case 85 -> 73;
            case 86 -> 123;
            case 87 -> 219;
            case 88 -> 78;
            case 89 -> 214;
            case 90 -> 127;
            case 91 -> 220;
            case 92 -> 21;
            case 93 -> 53;
            case 94 -> 210;
            case 95 -> 152;
            case 96 -> 235;
            case 97 -> 207;
            case 98 -> 246;
            case 99 -> 34;
            case 100 -> 108;
            case 101 -> 70;
            case 102 -> 85;
            case 103 -> 165;
            case 104 -> 32;
            case 105 -> 130;
            case 106 -> 4;
            case 107 -> 22;
            case 108 -> 28;
            case 109 -> 150;
            case 110 -> 41;
            case 111 -> 225;
            case 112 -> 178;
            case 113 -> 116;
            case 114 -> 238;
            case 115 -> 20;
            case 116 -> 180;
            case 117 -> 54;
            case 118 -> 72;
            case 119 -> 197;
            case 120 -> 88;
            case 121 -> 109;
            case 122 -> 136;
            case 123 -> 184;
            case 124 -> 91;
            case 125 -> 30;
            case 126 -> 8;
            case 127 -> 14;
            case 128 -> 139;
            case 129 -> 110;
            case 130 -> 176;
            case 131 -> 224;
            case 132 -> 126;
            case 133 -> 215;
            case 134 -> 131;
            case 135 -> 104;
            case 136 -> 193;
            case 137 -> 18;
            case 138 -> 45;
            case 139 -> 82;
            case 140 -> 56;
            case 141 -> 5;
            case 142 -> 174;
            case 143 -> 185;
            case 144 -> 111;
            case 145 -> 228;
            case 146 -> 242;
            case 147 -> 107;
            case 148 -> 71;
            case 149 -> 240;
            case 150 -> 173;
            case 151 -> 58;
            case 152 -> 132;
            case 153 -> 147;
            case 154 -> 2;
            case 155 -> 75;
            case 156 -> 198;
            case 157 -> 227;
            case 158 -> 7;
            case 159 -> 213;
            case 160 -> 253;
            case 161 -> 201;
            case 162 -> 47;
            case 163 -> 142;
            case 164 -> 144;
            case 165 -> 209;
            case 166 -> 84;
            case 167 -> 250;
            case 168 -> 149;
            case 169 -> 189;
            case 170 -> 226;
            case 171 -> 66;
            case 172 -> 254;
            case 173 -> 190;
            case 174 -> 29;
            case 175 -> 39;
            case 176 -> 76;
            case 177 -> 196;
            case 178 -> 81;
            case 179 -> 118;
            case 180 -> 74;
            case 181 -> 221;
            case 182 -> 46;
            case 183 -> 194;
            case 184 -> 191;
            case 185 -> 98;
            case 186 -> 100;
            case 187 -> 68;
            case 188 -> 101;
            case 189 -> 67;
            case 190 -> 155;
            case 191 -> 43;
            case 192 -> 63;
            case 193 -> 103;
            case 194 -> 231;
            case 195 -> 96;
            case 196 -> 24;
            case 197 -> 119;
            case 198 -> 62;
            case 199 -> 128;
            case 200 -> 95;
            case 201 -> 233;
            case 202 -> 40;
            case 203 -> 245;
            case 204 -> 57;
            case 205 -> 153;
            case 206 -> 154;
            case 207 -> 199;
            case 208 -> 159;
            case 209 -> 0;
            case 210 -> 59;
            case 211 -> 239;
            case 212 -> 125;
            case 213 -> 200;
            case 214 -> 99;
            case 215 -> 211;
            case 216 -> 105;
            case 217 -> 145;
            case 218 -> 15;
            case 219 -> 188;
            case 220 -> 52;
            case 221 -> 247;
            case 222 -> 12;
            case 223 -> 223;
            case 224 -> 92;
            case 225 -> 229;
            case 226 -> 27;
            case 227 -> 168;
            case 228 -> 112;
            case 229 -> 234;
            case 230 -> 90;
            case 231 -> 206;
            case 232 -> 25;
            case 233 -> 48;
            case 234 -> 121;
            case 235 -> 94;
            case 236 -> 237;
            case 237 -> 167;
            case 238 -> 241;
            case 239 -> 79;
            case 240 -> 10;
            case 241 -> 156;
            case 242 -> 192;
            case 243 -> 115;
            case 244 -> 202;
            case 245 -> 252;
            case 246 -> 169;
            case 247 -> 49;
            case 248 -> 1;
            case 249 -> 61;
            case 250 -> 11;
            case 251 -> 183;
            case 252 -> 16;
            case 253 -> 140;
            case 254 -> 243;
            default -> 160;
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

   public static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public void close() {
   }

   public InputSupplier method_14405(ResourceType var1, Identifier var2) {
      return null;
   }

   public Object method_14407(ResourceMetadataSerializer var1) {
      return null;
   }

   public void method_14408(ResourceType var1, String var2, String var3, ResultConsumer var4) {
   }

   public InputSupplier method_14410(String... var1) {
      return null;
   }

   public Set method_14406(ResourceType var1) {
      return null;
   }

   public ResourcePackInfo method_56926() {
      return this.m$$qy9qOtq6iaecUp9VtmGzGcpFKzykcXKQGQN7cgX3ftlQg8KOwhOZuGgajkStA6DMQDO0LTthWA8ejT8on8yaW48JDyWWCVG2H;
   }

   public static String m$$v0EaqSd0PqDViqaaR0Njy0FCWVSr8nybsZQXniFiLwDsr7Kow37sx0MdLs3SmcAwwhTC8Kt9cU5kMDJhRxrelIXmK8OATbOC2(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{121, 21, 39, -121, 122, -75, -28, 24, -27, -30, 26, 51, -46, 48};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 14];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
