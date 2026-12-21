package me.mioclient;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82;
import me.mioclient.m..T15vd92SGo4ioRoaknO5bXBgWzPiXSnJlOFM04YEWPn30wyjgOVG4gmnZO4ZEF8MXmaeyWCS6Mv4Mrp9fXCbvhHQRondDFj3n;
import me.mioclient.m..TZgQYOfileYzvjsLQ9Fdn0ZKXPPt43hknZD3yHKHsxHe8L6WDDVm4dArbek1an6T0zOqDEhIQb67DoIQhI3hLliFn0go1enFb;
import me.mioclient.m..g0hR7aOQHlJBpl52uHWuGTyo4ItjfIDYiBPoRi0jHn6KYFHC8W1cpUPjgW3MGo2rN5K178DEpfjyhUDFqjFHrBsnh8hwGH0yN;
import me.mioclient.m..pOP9ZR6d4KfRZEbsffwEu35bFRIMEqHfTWZmmqHpl5JEvcv1Ctd6LcrhpBCKOBRQANgCU1t0tM6Z2qNsRAqu52Yea6kHm2GnO;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.InvalidIdentifierException;

public interface m$$ApULTmtBHFxSoPBh1RH5OErs51tfcmtkue7wrZeJVr41I3rzOLTP7CkiEz20rTjSPoqKK9IKYWk29juThPEciHIeO0pxzRk95
   extends RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82 {
   pOP9ZR6d4KfRZEbsffwEu35bFRIMEqHfTWZmmqHpl5JEvcv1Ctd6LcrhpBCKOBRQANgCU1t0tM6Z2qNsRAqu52Yea6kHm2GnO m$$jnENOFLRa4D7qJAAcZj4fJhiMfI8kSG0nH0ap8pxwkd8Tcoqt6s3L6Obmrml6O6Wy2qwQzEx8Mo2s8BCRholUENVadaZt9Q76;
   Color m$$jXG0JPn1FUab68Z3juSfQr3vqIHrnSno2on0qU1qLXJPLa3Q7Dbvl9aZ5eD6FwgVRLJ53nsAUiOEFVQQwJMLwdSEKfTxeIK5t;
   long[] c;
   Integer[] d;
   Object[] e = new Object[24];
   String[] f = new String[24];

   static {
      a();
      long var0 = 2032791094616068620L;
      long[] var6 = new long[3];
      int var3 = 0;
      String var4 = "¼\nF\u0094\u0096ö\rá(µ\u008cÂöøä4\u008elg¥ªÜ\r\u0001";
      int var5 = "¼\nF\u0094\u0096ö\rá(µ\u008cÂöøä4\u008elg¥ªÜ\r\u0001".length();
      byte var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         var10001 = var3++;
         long var10004 = (
               (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L
            )
            ^ var0;
         byte var10003 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      c = var6;
      d = new Integer[3];
      m$$jnENOFLRa4D7qJAAcZj4fJhiMfI8kSG0nH0ap8pxwkd8Tcoqt6s3L6Obmrml6O6Wy2qwQzEx8Mo2s8BCRholUENVadaZt9Q76 = (pOP9ZR6d4KfRZEbsffwEu35bFRIMEqHfTWZmmqHpl5JEvcv1Ctd6LcrhpBCKOBRQANgCU1t0tM6Z2qNsRAqu52Yea6kHm2GnO)92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$5wIwFuF0tmMIOu4SdBcAmhN0SIb0nphzj58UcJSMUYHzZcXskbyNCGn1txhKVMtVBElZEd3npLBqIv1USXEKQO2dTqvT5PGx2
         .m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(
            pOP9ZR6d4KfRZEbsffwEu35bFRIMEqHfTWZmmqHpl5JEvcv1Ctd6LcrhpBCKOBRQANgCU1t0tM6Z2qNsRAqu52Yea6kHm2GnO.class
         );
      m$$jXG0JPn1FUab68Z3juSfQr3vqIHrnSno2on0qU1qLXJPLa3Q7Dbvl9aZ5eD6FwgVRLJ53nsAUiOEFVQQwJMLwdSEKfTxeIK5t = new Color(0, 0, 0, 0);
   }

   static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   static Field b(Class var0, String var1, Class var2) {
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

   static Class b(long var0) {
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

   static Field c(long var0) {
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
               var10 = b(869919033349046L);
            }
         }
      }
   }

   static Method d(long var0) {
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
               var21 = b(869919033349046L);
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
               var21 = b(869919033349046L);
            }
         }
      }
   }

   static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   static void a() {
      e[0] = "\b66\u001aa\r\u0006?q\u0012f\u0016K><S\\8\u0002\u0002A8n\u000b\t6A\r~\b\u0016\u001fINN\u0006\u000bcB<P25',D`\t\u000b\t\\Dq*.\u001bk\u000f@\u0007]\u001f. L&3>,\u0013I\u0010\u00076sFi\fS\u0007(\rG\u0013!\u0016p>Y\u0000Sd\\\u0018A3\r\u001a+\u001fD\u000e\f\u0015vGo\rT6v1j";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = boolean.class;
      f[2] = "java/lang/Boolean";
      e[3] = "{L+'QbuEl/Vy8D!ny}CeQ'LO^o}\u0019W]TA4\u0018p8Ylw9\r<bOf'LfcL2=JWscS8\f<_\u001aw0wABy2\tSdSS7zJY|zU%IF]\u0010L\u0001aZ}\u001b< MY~y@)QE_LJzHul{ns\r";
      e[4] = "RC@$`V'n]18tfcE7-";
      e[5] = "Lbpri\u001eQw(P(\u0013Iq";
      e[6] = void.class;
      f[6] = "java/lang/Void";
      e[7] = "a|pug|a|g)ks{7g7kf|F5i3\"";
      e[8] = float.class;
      f[8] = "java/lang/Float";
      e[9] = "^H\u0007W8%PA@_?>\u001d@\r\u001e;xU\u0015_O`+DD}}\u001a-e\u001dmp\u0010\r\u0003bPn+8duCv8/\u0002TM\u007f\u0007\u0012rh[Ph\beE\u0019s\u001d\fE`\u001fv\u001f0\n\u001a{{$+Dh{|g yBy}8<jHJQ5{rHXM\b>cWJ|b\u0003\u0004fG\n\u001a";
      e[10] = "K ]>htK Jbd{QkJ|dnV\u001a\u0018&0*";
      e[11] = "' ';'N))`3 Ud(-r#F re\u0019\tK(+Y=)d\u0007$k\u0017+M\u00021X\u001e&M\u0004\u0016B;zS\brl&\u001eN-/O0#I)\u0001Z'{e%-?\u0000\u001d\u0018r\u0001g\u0005vK=\u0011|a(\u0010stM9\u0007\u0015?s{2&R9=x.\u001aG?\u0007G'\u0016X\u0003&`\u0010{";
      e[12] = "\t\u001b\u0003:\u000bX\u0002\u0014\u0012ujV\t\u001f\u0016/";
      e[13] = "A\rc%x\t4 ~0 +u-f65";
      e[14] = "\t*\u001aT33\u0002%\u000b\u001b_0\f'\tTs";
      e[15] = "Ie5ZxSId*'#E[U#J\u0018\u0005\u0010ts`\u0007\u0005\u001aZ\u0014j&\bOA\u0011B>\u0012(H,Z\"\u0012%H8`\u0019\u0019,r E\u0005)(p\bU\"\u000f+d6u-#\u001bm,|+\u0017<sv{94H;\u000bV,;\u0011`\u000b\u0016\u00034-w\u000bK-\u0014Igqe7\u0003\u0016R#Bw&H3I[\"\u0004Npv[!\rw3;\u0017=W\tl7_&i";
      e[16] = ")\u0014\u00130.=v\u000e\u0012pT3?]\u000f5%9^!F\u0012%\u0019oJ#,-\t(A\u001b(1)#-67=/*;\u0010)\u0013'W8F*j\u0006Z\u001b\u0003\u0018\u00151~:F\u000en\u0006#\u000e x0:} \u0006p6hq\u000e\u0012r\b4i\u0018F\f\u0004;,\u000e \u001a\u0010\u001b^\u0018\u000f1/hu:E\u0018d\t\"?MHj9o\fCrj8pqL%),+\t\u001b1+,\u0013J\u001f!o;-\u000f\u001ar&V/\u001dB6h;o\u0003\u001f3T";
      e[17] = "\u0002%\u000bcD\u0007\u0002$\u0014\u001e\u001f\u0011\u0010/</\u0016\\N%/$\u0003[f8\u000b.=E^$6S:\\\u0003\u0017-%\u0005Svr\u001e_\u000bTp.(`\u001a\\\f$\u000foC_\u0007)>#:ff\u00136T7zv'\u001dq\"{S\u000e-`\u0005C\u0002$)A:D}/0d%rV\u000fNg3os3\u0010s=WY\bw#FZ\u0003z\u001cy\u0019ZCJ\u000bz\u0017\u0004Fu\u000by\u001e=\u00018M'\u000b[E-\u001bez";
      e[18] = "r\u000e\u001a\u0004~&?\u000e\\\u0010Dr/\u001b=\u0013 `/gS\u0019/o+\r\u001fJ 'B";
      e[19] = "o\u0003\u0002y\u0019;?\u000eX%yd}@a&\u001dY0,\u00006$Q:\u0015Y-CY\u00116\u0006q\b_k,G\u001348\u0010P\b4Fl#\u0002D\u0003\"A!\u0001\u0000%#G\u001c \u007f6\u0004}<U\u0005/&:h%\t12z\f\u0017\u0004\u0014\u0017y\u000f>h\u0004$P;\u0007D:\u00171a,V!\u001b[\u001c\u001c@\u0014\u001a8)'WHFo(\u0014A6\to?\u00059q\u000b1*RG.\u0007y1l";
      e[20] = "Clq=\b\u001a\u0013a+ahEQ/rg\"m%@\u000eUVI\u00178'77M m\u0013v\u0015i\u0018G\u0013jS\\;R)C\u0013I\u0018B\u0015W.G\u001dHz2\u0017Z>~\u001af\u0019D\fm;\\T\u001a3`\u0017R\u0012X;MuS\u0019Z\u0001>\u0018s*[4<waP\u001c&m'}\rz\u001c>:f\u0015\u0010\u0012i\u000b\fWN\u0004{2r\u0018N\u0013jJp\fMDyup\u000fD}:8<\u0013\u001e\u0003e4t\b ";
      e[21] = "&B\u0011f\bkcGB/e:p\\19\u001d5t \u00049\blg\u001f\u0004:\u0001U";
      e[22] = "J$8R;p\u0015>9\u0012A~\\m$W0t=\u0011mp0T\fz\bN8DKq0J$d@\u001d\u001dU(bI\u000b;K\u0006j4\bmH\u007fK9+(z\u0000|\u001d\nml{K@>\u000b\u001a%w\u001e\u0010-\u0012#%\u0012>9\u0010\u001dy\n(mn\u0011vO>\u000bx\u0005V=($S:%\u0016\nnzqDA\u000ff*\u007ft\f<h\u0010\u007fu\u0013AgG<aH90S>ap";
      e[23] = "AT\u0003yps\u001dB_|\u0015c\u0017O\u0002p|o.A\u0002`x\tIZVf+w\u0016V\u001e}\u0015";
   }

   static CallSite a(Lookup var0, String var1, MethodType var2) {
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
            "me/mioclient/m$$ApULTmtBHFxSoPBh1RH5OErs51tfcmtkue7wrZeJVr41I3rzOLTP7CkiEz20rTjSPoqKK9IKYWk29juThPEciHIeO0pxzRk95"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 228 && var6 != 'c' && var6 != 'f' && var6 != 253) {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 236) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 212) {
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
            } else if (var6 == 'c') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'f') {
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

   static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
   }

   static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9739;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }

   static int a(long var0) {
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
               case 0 -> 26;
               case 1 -> 4;
               case 2 -> 3;
               case 3 -> 58;
               case 4 -> 46;
               case 5 -> 2;
               case 6 -> 8;
               case 7 -> 56;
               case 8 -> 15;
               case 9 -> 25;
               case 10 -> 50;
               case 11 -> 28;
               case 12 -> 12;
               case 13 -> 45;
               case 14 -> 23;
               case 15 -> 37;
               case 16 -> 53;
               case 17 -> 44;
               case 18 -> 13;
               case 19 -> 16;
               case 20 -> 60;
               case 21 -> 10;
               case 22 -> 34;
               case 23 -> 22;
               case 24 -> 39;
               case 25 -> 19;
               case 26 -> 14;
               case 27 -> 35;
               case 28 -> 27;
               case 29 -> 11;
               case 30 -> 29;
               case 31 -> 63;
               case 32 -> 32;
               case 33 -> 52;
               case 34 -> 7;
               case 35 -> 0;
               case 36 -> 41;
               case 37 -> 30;
               case 38 -> 48;
               case 39 -> 31;
               case 40 -> 17;
               case 41 -> 24;
               case 42 -> 47;
               case 43 -> 57;
               case 44 -> 61;
               case 45 -> 55;
               case 46 -> 59;
               case 47 -> 33;
               case 48 -> 62;
               case 49 -> 21;
               case 50 -> 36;
               case 51 -> 5;
               case 52 -> 54;
               case 53 -> 49;
               case 54 -> 43;
               case 55 -> 40;
               case 56 -> 38;
               case 57 -> 18;
               case 58 -> 20;
               case 59 -> 42;
               case 60 -> 51;
               case 61 -> 1;
               case 62 -> 9;
               default -> 6;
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

   default void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      TZgQYOfileYzvjsLQ9Fdn0ZKXPPt43hknZD3yHKHsxHe8L6WDDVm4dArbek1an6T0zOqDEhIQb67DoIQhI3hLliFn0go1enFb var1, Color[] var2, Color var3
   ) {
      T15vd92SGo4ioRoaknO5bXBgWzPiXSnJlOFM04YEWPn30wyjgOVG4gmnZO4ZEF8MXmaeyWCS6Mv4Mrp9fXCbvhHQRondDFj3n.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
         g0hR7aOQHlJBpl52uHWuGTyo4ItjfIDYiBPoRi0jHn6KYFHC8W1cpUPjgW3MGo2rN5K178DEpfjyhUDFqjFHrBsnh8hwGH0yN.m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
            var3, a<"ì">(var2[0], 1506041596332031L)
         ),
         g0hR7aOQHlJBpl52uHWuGTyo4ItjfIDYiBPoRi0jHn6KYFHC8W1cpUPjgW3MGo2rN5K178DEpfjyhUDFqjFHrBsnh8hwGH0yN.m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
            var3, a<"ì">(var2[1], 1506041596332031L)
         )
      );
   }

   default Color[] m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      TZgQYOfileYzvjsLQ9Fdn0ZKXPPt43hknZD3yHKHsxHe8L6WDDVm4dArbek1an6T0zOqDEhIQb67DoIQhI3hLliFn0go1enFb var1
   ) {
      return new Color[]{
         (Color)a<"ì">(var1.m$$TddcUKDI7TOOBw3M7NZldvCBNE2MgpZ8cW8E2DanFNae272LDxj7t0jJsUMUKJxLCFAZwshwgyxAkZlAMocPfPg8mDC6Hax40, 1278248543480220L),
         (Color)a<"ì">(var1.m$$isKs2wuhpN74XCSVsPIVHfzotRuvkSBp0chuPv83x9dr4ZZoALfCtnQOIEKsRmMaW7BXu2Jcoem0ToLwFhOlFJ1coFJwWeLHT, 1278248543480220L)
      };
   }

   default void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      TZgQYOfileYzvjsLQ9Fdn0ZKXPPt43hknZD3yHKHsxHe8L6WDDVm4dArbek1an6T0zOqDEhIQb67DoIQhI3hLliFn0go1enFb var1, Entity var2, MatrixStack var3
   ) {
      Color[] var4 = a<"ì">(this, var1, 1593465107676226L);
      if (a<"ì">(
         (Boolean)a<"ì">(var1.m$$cD1zBm9fbnkd3BLyN0ZuZjCKIOSwDZBdlH5QzdVqnGl9PZmH4SkFlotS2SpMXt4iSZd7SlUKCHFsIx1FaSBnyyaYU23GPrqUk, 1278248543480220L),
         1654715113726375L
      )) {
         float var5 = a<"ì">(var1, var2, a(18775, 8832156477618614110L), 1229621264319563L);
         var4 = new Color[]{
            g0hR7aOQHlJBpl52uHWuGTyo4ItjfIDYiBPoRi0jHn6KYFHC8W1cpUPjgW3MGo2rN5K178DEpfjyhUDFqjFHrBsnh8hwGH0yN.m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
               var4[0], (int)(var5 * a<"ì">(var4[0], 1506041596332031L))
            ),
            g0hR7aOQHlJBpl52uHWuGTyo4ItjfIDYiBPoRi0jHn6KYFHC8W1cpUPjgW3MGo2rN5K178DEpfjyhUDFqjFHrBsnh8hwGH0yN.m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(
               var4[1], (int)(var5 * a<"ì">(var4[1], 1506041596332031L))
            )
         };
      }

      label54: {
         try {
            T15vd92SGo4ioRoaknO5bXBgWzPiXSnJlOFM04YEWPn30wyjgOVG4gmnZO4ZEF8MXmaeyWCS6Mv4Mrp9fXCbvhHQRondDFj3n.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
               var4[0], var4[1]
            );
            if (!a<"ì">(
                  (Boolean)a<"ì">(var1.m$$xkvLizplNaXdEOYibBefVzIpnBKU1aabYGceJGZB4E87IUU3bchGhCvMPk3KRdRsRnHCkVIxO5UKrKTFKDL1NrYs7UBqqdCRB, 1278248543480220L),
                  1654715113726375L
               )
               || !(var2 instanceof PlayerEntity)) {
               break label54;
            }
         } catch (InvalidIdentifierException var9) {
            throw a(var9);
         }

         PlayerEntity var10 = (PlayerEntity)var2;

         try {
            if (a<"ì">(
               92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$vv2moGHmva8usg6yExBFD762bvfyagfxd1YZtsA0loLJrVWfJCYOyBR80w5bwATO42sZv3q10jyibSu3v5OXcS9yxvOHcHgRc,
               var10,
               a(31963, 7048139839779068624L),
               1407900405185858L
            )) {
               a<"ì">(
                  this,
                  var1,
                  var4,
                  (Color)a<"ì">(
                     m$$jnENOFLRa4D7qJAAcZj4fJhiMfI8kSG0nH0ap8pxwkd8Tcoqt6s3L6Obmrml6O6Wy2qwQzEx8Mo2s8BCRholUENVadaZt9Q76.m$$ROpn2r9dnd1wJ0LPlJFOmekzMIlYpTeWD3ArbEgDxryxF72gSa77K24pOIzY9WPQemXsY6Ncindp0XDAqZ1JUmEw6hCMsLQrY,
                     1278248543480220L
                  ),
                  1142028414913304L
               );
            }
         } catch (InvalidIdentifierException var8) {
            throw a(var8);
         }

         try {
            if (a<"ì">(
               92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$vv2moGHmva8usg6yExBFD762bvfyagfxd1YZtsA0loLJrVWfJCYOyBR80w5bwATO42sZv3q10jyibSu3v5OXcS9yxvOHcHgRc,
               var10,
               1350099527076525L
            )) {
               a<"ì">(
                  this,
                  var1,
                  var4,
                  (Color)a<"ì">(
                     m$$jnENOFLRa4D7qJAAcZj4fJhiMfI8kSG0nH0ap8pxwkd8Tcoqt6s3L6Obmrml6O6Wy2qwQzEx8Mo2s8BCRholUENVadaZt9Q76.m$$AyADg0UdtiNPJeLDI2QBBIjozC7GPbjwEwmsbkzk3CpKpMMfzbu8G4zEZDJRAiKzm5SdmPsW1NVspkXtXpXJgJ8NlUNt7UrdT,
                     1278248543480220L
                  ),
                  1142028414913304L
               );
            }
         } catch (InvalidIdentifierException var7) {
            throw a(var7);
         }
      }

      if (var2 instanceof PlayerEntity var11) {
         try {
            if (a<"ì">(var1, a(25029, 8542050134353332175L), 1095703240667251L)) {
               var11.field_42108.field_42109 = 0.0F;
               var11.field_42108.field_42110 = 0.0F;
               var11.field_42108.field_42111 = 0.0F;
            }
         } catch (InvalidIdentifierException var6) {
            throw a(var6);
         }
      }

      T15vd92SGo4ioRoaknO5bXBgWzPiXSnJlOFM04YEWPn30wyjgOVG4gmnZO4ZEF8MXmaeyWCS6Mv4Mrp9fXCbvhHQRondDFj3n.m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
         var3, var2
      );
   }

   default boolean m$$QNmhDM27eGY3w8yYdwou28pZAnxCe9LFLNaHTHzwlcF31i6PiUkv81WirfqrEuGVY4yJyJ7NbYNaqzecc1yCQ6HqRujo02ujU() {
      return false;
   }
}
