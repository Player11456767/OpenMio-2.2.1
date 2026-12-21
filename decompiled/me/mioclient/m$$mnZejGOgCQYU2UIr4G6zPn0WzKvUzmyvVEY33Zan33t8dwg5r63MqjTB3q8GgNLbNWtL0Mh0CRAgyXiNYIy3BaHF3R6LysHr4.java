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
import java.util.ArrayList;
import java.util.List;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;

public enum m$$mnZejGOgCQYU2UIr4G6zPn0WzKvUzmyvVEY33Zan33t8dwg5r63MqjTB3q8GgNLbNWtL0Mh0CRAgyXiNYIy3BaHF3R6LysHr4 {
   m$$RSe7Gv90IvcdOonjKf94UcQbbBDAMGUrwuc1Wi8oj1gXUXwKD7Tem14VLjFFNDltAAWki0NMiZ2JZqlGUeKEikIk62MMn1J16,
   m$$hkHS6mEomh80YwSdD0jkkg6PDhbZyRavfotlPrU1SbtIc9sSBoJ1eikvTp2qgL1engOZRvQRSDEz5ksNxvtv3l65xCCmLYOP7,
   m$$1UPCQC7CcGmQdaRUWp6FSUpxg0xqIpqFDKzDkLOCu7QTfX79smcRCTUQnjDAaFSGLxL1dUkBOgJCLLEMmmz0KefUhlA6VVWBU,
   m$$0ly4isl9mzmwmWPbHwURy1txlOD9vXveQrqodCESzpEM1DuvZ52j6LTeqldbZZy89V2Hgudo82FPF5ov7e6wtubTXjTdLf8ng;

   public final List m$$Mf9n5D0hPRHoBhhOmaGXmnruuTn8sYZSX0NzU6ku5U2M6Hpr4qZRJSbXvTql6c8hzfuGbXJTjjICXICq6qnAaivTiqNNtJfKo = new ArrayList();
   public static final String[] a;
   public static final String[] b;
   public static final Object[] c = new Object[18];
   public static final String[] d = new String[18];

   public m$$mnZejGOgCQYU2UIr4G6zPn0WzKvUzmyvVEY33Zan33t8dwg5r63MqjTB3q8GgNLbNWtL0Mh0CRAgyXiNYIy3BaHF3R6LysHr4(int... var3) {
      for (int var7 : var3) {
         a<"u">(
            this.m$$Mf9n5D0hPRHoBhhOmaGXmnruuTn8sYZSX0NzU6ku5U2M6Hpr4qZRJSbXvTql6c8hzfuGbXJTjjICXICq6qnAaivTiqNNtJfKo,
            a<"ù">(var7, 1122826219852316L),
            1236474693256585L
         );
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      a();
      String[] var13 = new String[5];
      int var11 = 0;
      String var10;
      int var12 = (var10 = (String).m$$5Cv4Ec1pHMLa2BbiElwPevJEYAj5xRK0eCpoOSgDvvwdOi0aGM79VxMMAxRFF8dbUOwrX3vBMR2TLUiQawX6tRaAyWH7nDotT<"Q4SBs7XA8pMUUrJtenMN",2040419997>())
         .length();
      char var9 = 6;
      int var17 = -1;

      label71:
      while (true) {
         byte var10000 = 21;
         String var10001 = var10.substring(++var17, var17 + var9);
         byte var10002 = -1;

         while (true) {
            label66: {
               char[] var39 = var10001.toCharArray();
               int var10004 = var39.length;
               int var14 = 0;
               byte var42 = var10000;
               var33 = var39;
               int var24 = var10004;
               byte var49;
               char[] var55;
               int var10006;
               if (var10004 <= 1) {
                  var55 = var39;
                  var49 = var10000;
                  var10006 = var14;
               } else {
                  var42 = var10000;
                  var24 = var10004;
                  if (var10004 <= var14) {
                     break label66;
                  }

                  var55 = var39;
                  var49 = var10000;
                  var10006 = var14;
               }

               while (true) {
                  var55[var10006] = (char)(var55[var10006] ^ var49 ^ switch (var14 % 7) {
                     case 0 -> 56;
                     case 1 -> 124;
                     case 2 -> 28;
                     case 3 -> 102;
                     case 4 -> 124;
                     case 5 -> 80;
                     default -> 122;
                  });
                  var14++;
                  if (var42 == 0) {
                     var10006 = var42;
                     var55 = var33;
                     var49 = var42;
                  } else {
                     if (var24 <= var14) {
                        break;
                     }

                     var55 = var33;
                     var49 = var42;
                     var10006 = var14;
                  }
               }
            }

            String var44 = new String(var33).intern();
            switch (var10002) {
               case 0:
                  var13[var11++] = var44;
                  if ((var17 += var9) >= var12) {
                     a = var13;
                     b = new String[5];
                     long var1 = 380340139211766902L;
                     long[] var0 = new long[7];
                     int var4 = 0;
                     String var5;
                     int var6 = (var5 = (String).m$$5Cv4Ec1pHMLa2BbiElwPevJEYAj5xRK0eCpoOSgDvvwdOi0aGM79VxMMAxRFF8dbUOwrX3vBMR2TLUiQawX6tRaAyWH7nDotT<"B1f9h16ecpmlXsrQ94LF",1070098927>())
                        .length();
                     byte var3 = 0;

                     label45:
                     while (true) {
                        byte var26 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var26, var3)
                           .getBytes(
                              (String).m$$5Cv4Ec1pHMLa2BbiElwPevJEYAj5xRK0eCpoOSgDvvwdOi0aGM79VxMMAxRFF8dbUOwrX3vBMR2TLUiQawX6tRaAyWH7nDotT<"3nnIfc1stFaF0NMkrmTJ",31392865>()
                           );
                        long[] var19 = var0;
                        int var27 = var4++;
                        long var37 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var45 = -1;

                        while (true) {
                           long var54 = var37 ^ var1;
                           switch (var45) {
                              case 0:
                                 var19[var27] = var54;
                                 if (var3 >= var6) {
                                    m$$RSe7Gv90IvcdOonjKf94UcQbbBDAMGUrwuc1Wi8oj1gXUXwKD7Tem14VLjFFNDltAAWki0NMiZ2JZqlGUeKEikIk62MMn1J16 = new m$$mnZejGOgCQYU2UIr4G6zPn0WzKvUzmyvVEY33Zan33t8dwg5r63MqjTB3q8GgNLbNWtL0Mh0CRAgyXiNYIy3BaHF3R6LysHr4(
                                       1, 2, (int)var0[5]
                                    );
                                    m$$hkHS6mEomh80YwSdD0jkkg6PDhbZyRavfotlPrU1SbtIc9sSBoJ1eikvTp2qgL1engOZRvQRSDEz5ksNxvtv3l65xCCmLYOP7 = new m$$mnZejGOgCQYU2UIr4G6zPn0WzKvUzmyvVEY33Zan33t8dwg5r63MqjTB3q8GgNLbNWtL0Mh0CRAgyXiNYIy3BaHF3R6LysHr4(
                                       3, 4, 5
                                    );
                                    m$$1UPCQC7CcGmQdaRUWp6FSUpxg0xqIpqFDKzDkLOCu7QTfX79smcRCTUQnjDAaFSGLxL1dUkBOgJCLLEMmmz0KefUhlA6VVWBU = new m$$mnZejGOgCQYU2UIr4G6zPn0WzKvUzmyvVEY33Zan33t8dwg5r63MqjTB3q8GgNLbNWtL0Mh0CRAgyXiNYIy3BaHF3R6LysHr4(
                                       (int)var0[1], (int)var0[6], (int)var0[0]
                                    );
                                    m$$0ly4isl9mzmwmWPbHwURy1txlOD9vXveQrqodCESzpEM1DuvZ52j6LTeqldbZZy89V2Hgudo82FPF5ov7e6wtubTXjTdLf8ng = new m$$mnZejGOgCQYU2UIr4G6zPn0WzKvUzmyvVEY33Zan33t8dwg5r63MqjTB3q8GgNLbNWtL0Mh0CRAgyXiNYIy3BaHF3R6LysHr4(
                                       (int)var0[3], (int)var0[2], (int)var0[4]
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 var19[var27] = var54;
                                 if (var3 < var6) {
                                    continue label45;
                                 }

                                 var6 = (var5 = (String).m$$5Cv4Ec1pHMLa2BbiElwPevJEYAj5xRK0eCpoOSgDvvwdOi0aGM79VxMMAxRFF8dbUOwrX3vBMR2TLUiQawX6tRaAyWH7nDotT<"Ypzfl5NX6jJOpeNvRK9d",1940055971>())
                                    .length();
                                 var3 = 0;
                           }

                           byte var28 = var3;
                           var3 += 8;
                           var7 = var5.substring(var28, var3)
                              .getBytes(
                                 (String).m$$5Cv4Ec1pHMLa2BbiElwPevJEYAj5xRK0eCpoOSgDvvwdOi0aGM79VxMMAxRFF8dbUOwrX3vBMR2TLUiQawX6tRaAyWH7nDotT<"om7DtOnkaSyri968ZVsQ",1461016909>()
                              );
                           var19 = var0;
                           var27 = var4++;
                           var37 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var45 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var44;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label71;
                  }

                  var12 = (var10 = (String).m$$5Cv4Ec1pHMLa2BbiElwPevJEYAj5xRK0eCpoOSgDvvwdOi0aGM79VxMMAxRFF8dbUOwrX3vBMR2TLUiQawX6tRaAyWH7nDotT<"oWt8VYYWPU8W9SVugK45",1295511356>())
                     .length();
                  var9 = 6;
                  var17 = -1;
            }

            var10000 = 113;
            var10001 = var10.substring(++var17, var17 + var9);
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
               var10 = b(352491911979440L);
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
               var21 = b(352491911979440L);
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
               var21 = b(352491911979440L);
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
            "me/mioclient/m$$mnZejGOgCQYU2UIr4G6zPn0WzKvUzmyvVEY33Zan33t8dwg5r63MqjTB3q8GgNLbNWtL0Mh0CRAgyXiNYIy3BaHF3R6LysHr4"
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
         if (var6 != 'H' && var6 != 234 && var6 != 196 && var6 != 'K') {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'u') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 249) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'H') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 234) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 196) {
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
      int var2 = (var0 ^ 12378) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 213;
            case 1 -> 70;
            case 2 -> 109;
            case 3 -> 143;
            case 4 -> 200;
            case 5 -> 195;
            case 6 -> 147;
            case 7 -> 204;
            case 8 -> 237;
            case 9 -> 27;
            case 10 -> 87;
            case 11 -> 241;
            case 12 -> 88;
            case 13 -> 17;
            case 14 -> 206;
            case 15 -> 253;
            case 16 -> 97;
            case 17 -> 217;
            case 18 -> 208;
            case 19 -> 89;
            case 20 -> 32;
            case 21 -> 175;
            case 22 -> 25;
            case 23 -> 171;
            case 24 -> 210;
            case 25 -> 76;
            case 26 -> 138;
            case 27 -> 129;
            case 28 -> 186;
            case 29 -> 154;
            case 30 -> 83;
            case 31 -> 79;
            case 32 -> 112;
            case 33 -> 146;
            case 34 -> 33;
            case 35 -> 47;
            case 36 -> 0;
            case 37 -> 157;
            case 38 -> 73;
            case 39 -> 222;
            case 40 -> 99;
            case 41 -> 94;
            case 42 -> 24;
            case 43 -> 230;
            case 44 -> 245;
            case 45 -> 189;
            case 46 -> 14;
            case 47 -> 153;
            case 48 -> 43;
            case 49 -> 4;
            case 50 -> 214;
            case 51 -> 61;
            case 52 -> 93;
            case 53 -> 233;
            case 54 -> 22;
            case 55 -> 131;
            case 56 -> 194;
            case 57 -> 9;
            case 58 -> 12;
            case 59 -> 209;
            case 60 -> 176;
            case 61 -> 227;
            case 62 -> 126;
            case 63 -> 140;
            case 64 -> 133;
            case 65 -> 115;
            case 66 -> 240;
            case 67 -> 196;
            case 68 -> 40;
            case 69 -> 145;
            case 70 -> 103;
            case 71 -> 239;
            case 72 -> 54;
            case 73 -> 242;
            case 74 -> 108;
            case 75 -> 160;
            case 76 -> 53;
            case 77 -> 44;
            case 78 -> 229;
            case 79 -> 41;
            case 80 -> 149;
            case 81 -> 66;
            case 82 -> 107;
            case 83 -> 48;
            case 84 -> 255;
            case 85 -> 71;
            case 86 -> 215;
            case 87 -> 228;
            case 88 -> 179;
            case 89 -> 235;
            case 90 -> 74;
            case 91 -> 150;
            case 92 -> 92;
            case 93 -> 80;
            case 94 -> 111;
            case 95 -> 28;
            case 96 -> 142;
            case 97 -> 98;
            case 98 -> 232;
            case 99 -> 192;
            case 100 -> 201;
            case 101 -> 86;
            case 102 -> 39;
            case 103 -> 152;
            case 104 -> 162;
            case 105 -> 188;
            case 106 -> 104;
            case 107 -> 135;
            case 108 -> 21;
            case 109 -> 84;
            case 110 -> 173;
            case 111 -> 35;
            case 112 -> 113;
            case 113 -> 134;
            case 114 -> 144;
            case 115 -> 187;
            case 116 -> 85;
            case 117 -> 185;
            case 118 -> 193;
            case 119 -> 52;
            case 120 -> 16;
            case 121 -> 102;
            case 122 -> 197;
            case 123 -> 246;
            case 124 -> 49;
            case 125 -> 82;
            case 126 -> 59;
            case 127 -> 158;
            case 128 -> 163;
            case 129 -> 1;
            case 130 -> 202;
            case 131 -> 164;
            case 132 -> 58;
            case 133 -> 199;
            case 134 -> 19;
            case 135 -> 10;
            case 136 -> 26;
            case 137 -> 190;
            case 138 -> 137;
            case 139 -> 36;
            case 140 -> 238;
            case 141 -> 105;
            case 142 -> 236;
            case 143 -> 13;
            case 144 -> 95;
            case 145 -> 72;
            case 146 -> 174;
            case 147 -> 128;
            case 148 -> 207;
            case 149 -> 5;
            case 150 -> 6;
            case 151 -> 169;
            case 152 -> 77;
            case 153 -> 42;
            case 154 -> 219;
            case 155 -> 119;
            case 156 -> 117;
            case 157 -> 136;
            case 158 -> 123;
            case 159 -> 141;
            case 160 -> 159;
            case 161 -> 247;
            case 162 -> 178;
            case 163 -> 60;
            case 164 -> 62;
            case 165 -> 127;
            case 166 -> 252;
            case 167 -> 101;
            case 168 -> 191;
            case 169 -> 78;
            case 170 -> 68;
            case 171 -> 151;
            case 172 -> 63;
            case 173 -> 243;
            case 174 -> 251;
            case 175 -> 11;
            case 176 -> 29;
            case 177 -> 15;
            case 178 -> 130;
            case 179 -> 45;
            case 180 -> 122;
            case 181 -> 226;
            case 182 -> 166;
            case 183 -> 205;
            case 184 -> 55;
            case 185 -> 96;
            case 186 -> 249;
            case 187 -> 211;
            case 188 -> 221;
            case 189 -> 3;
            case 190 -> 121;
            case 191 -> 90;
            case 192 -> 165;
            case 193 -> 244;
            case 194 -> 34;
            case 195 -> 75;
            case 196 -> 106;
            case 197 -> 231;
            case 198 -> 23;
            case 199 -> 57;
            case 200 -> 18;
            case 201 -> 182;
            case 202 -> 91;
            case 203 -> 156;
            case 204 -> 180;
            case 205 -> 212;
            case 206 -> 172;
            case 207 -> 120;
            case 208 -> 81;
            case 209 -> 220;
            case 210 -> 69;
            case 211 -> 37;
            case 212 -> 181;
            case 213 -> 124;
            case 214 -> 114;
            case 215 -> 203;
            case 216 -> 167;
            case 217 -> 31;
            case 218 -> 198;
            case 219 -> 170;
            case 220 -> 234;
            case 221 -> 218;
            case 222 -> 7;
            case 223 -> 64;
            case 224 -> 65;
            case 225 -> 56;
            case 226 -> 110;
            case 227 -> 116;
            case 228 -> 51;
            case 229 -> 248;
            case 230 -> 183;
            case 231 -> 184;
            case 232 -> 155;
            case 233 -> 46;
            case 234 -> 125;
            case 235 -> 20;
            case 236 -> 168;
            case 237 -> 177;
            case 238 -> 30;
            case 239 -> 225;
            case 240 -> 38;
            case 241 -> 148;
            case 242 -> 50;
            case 243 -> 139;
            case 244 -> 161;
            case 245 -> 8;
            case 246 -> 100;
            case 247 -> 132;
            case 248 -> 2;
            case 249 -> 67;
            case 250 -> 224;
            case 251 -> 254;
            case 252 -> 223;
            case 253 -> 250;
            case 254 -> 118;
            default -> 216;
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

   public static void a() {
      c[0] = "0\u0017\u0013\u000e1v>\u001eT\u00066ms\u001f\u0019G5w\u0007\u0017W$\u0017~\u001e#d6jL\u0014\u0000\t$nc\r\u001c\r4\"R+'G\u000e!o\u000b7dPkC<\u001c\u000eP,!9\u0005ZV*/n?L\t\f[n\u0003\u0005$?W\u0011\u0010s4,Um?US\u001bK\u001c\u0015D;1W\u0004;DP\u001ax\u00154\u000e1nU$\u0001u\u0011l";
      c[1] = "P\t\u0016\u001a&qb*\u0018\u0013aye1U\u0012,8f+!\u001ab[D\"8.QI9\u00102\r<[=?+\u00118Kq\u000e\r*rqr3-:Q/8\u001f\u001a\u0011;/\u007f}\u001f\bo)ysH2yv_\u0007H\u000e0[l\u000b7\u001dFK\u007f\tK2`,H\u0017:\u0018qDb\u000b\"6q/I$39;N=\t\u0002\f@n?~";
      c[2] = int.class;
      d[2] = "java/lang/Integer";
      c[3] = boolean.class;
      d[3] = "java/lang/Boolean";
      c[4] = "3#\u000f[2\u001f-+\u0015\u0014P\u0003*6";
      c[5] = "a\u0006$$\u0012Ej\t5ksKa\u000211";
      c[6] = "X\u001eV\u0002\u0006)S\u0011GMa+F\u001aG\u0006Z";
      c[7] = "z\u0012[\t\bbq\u001dJFc`e\u001e";
      c[8] = "zb5'6pqm$h[pqp0";
      c[9] = "|ua,4\u001fwzpcI\u0007d}y*";
      c[10] = "\u000078GA+2\u00146N\u0006#5\u000f{OKb6\u0015\u000fG\u0005\u0001\u0014\u001c\u0016s6\u0013i.\u001cP[\u0001m\u0001\u0005L_\u0011!0#w\u0015+\"\r\u0003g6uh!4L\\u/C1U\bs)Mfo\u001e,\u000f9fSW\u0001<5\u0019@!\u0011/7eo\u0007v\u0018)\u0014E\u0016\u001e25\fk\u0016u\u0019\u001a\u001dd\\\u0014m7,Q'4o@";
      c[11] = "<g\t\u0017vh},\u0003e,'*&\u0001Z539]7\u000b\u0010kfE\u0014$;l;$'\u001f a>_6\u001f6g9&\"+34Kz \u001a9q?X\u0017\u0014$;y`\u001a:#HtY@:\u0005Ndt'\u0015)Y\\S\u0014\u001evm`d#\u0006\u0014Eye\u0004\n\u0012Q}b\u0003\u000397o\"\u0004\u0018\u0015Z=Ay\\0od,\u001c\u0019qoc\u001dC\t'rg\"@\tth\u0006";
      c[12] = "\u001fI\u001f\rIsS\u001eD\u001f%jKGZ\u0002bz\"\u001eC\u0003FuAYM\r\u001b\u0014\u001cBXV\u001al]\u001d\u0016\u0002%)H\u001bE\u0003Be\u001f@Wo";
      c[13] = "/a:$i?)m%&\u001bnsk?!zco\rx'j9vw)+'z\u00147/&bd+4/ux\u0005";
      c[14] = ")=/>\u0017Chv%LVIw:27(\u001f)wb>\u0011N+; L";
      c[15] = "-R+ig9m\\&+\u001fyxT78Xi\u0011\t31}6tLr1z\u0007-R+ig9m\\&+\u001f";
      c[16] = "8Z*N\u0006^y\u0011 <\\\u0011.j&LhbI]\n\u0002YvDN\u0006f\u0005\f:C\u0014RdXCJ\u0018B\u0007e;@7\u0006ZqCi7v\u0005LPF9VGZOK\u001f`~lo\u0010<nZL\u007fl?\u0007_z}F\u001eY_[Z\u0011\u0001MS\u0002Pm$XDr:Jj\fTyp\u0018f\u0002Bx^dZ\u0003\u0003\r?RcR\u0001A} ";
      c[17] = "V\u0002\u0018-$nP\u000e\u0007/V=\u0001\u0002az9%Q\f\u001b+5h\u0012n[-8-\fQX-k7m";
   }

   public static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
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
               case 0 -> 4;
               case 1 -> 6;
               case 2 -> 5;
               case 3 -> 25;
               case 4 -> 31;
               case 5 -> 32;
               case 6 -> 20;
               case 7 -> 59;
               case 8 -> 2;
               case 9 -> 23;
               case 10 -> 33;
               case 11 -> 48;
               case 12 -> 35;
               case 13 -> 54;
               case 14 -> 49;
               case 15 -> 58;
               case 16 -> 7;
               case 17 -> 57;
               case 18 -> 9;
               case 19 -> 17;
               case 20 -> 43;
               case 21 -> 60;
               case 22 -> 63;
               case 23 -> 30;
               case 24 -> 36;
               case 25 -> 45;
               case 26 -> 55;
               case 27 -> 42;
               case 28 -> 19;
               case 29 -> 47;
               case 30 -> 11;
               case 31 -> 16;
               case 32 -> 37;
               case 33 -> 18;
               case 34 -> 61;
               case 35 -> 46;
               case 36 -> 50;
               case 37 -> 28;
               case 38 -> 44;
               case 39 -> 41;
               case 40 -> 62;
               case 41 -> 56;
               case 42 -> 22;
               case 43 -> 1;
               case 44 -> 27;
               case 45 -> 34;
               case 46 -> 39;
               case 47 -> 15;
               case 48 -> 52;
               case 49 -> 40;
               case 50 -> 26;
               case 51 -> 24;
               case 52 -> 8;
               case 53 -> 38;
               case 54 -> 21;
               case 55 -> 3;
               case 56 -> 53;
               case 57 -> 0;
               case 58 -> 51;
               case 59 -> 10;
               case 60 -> 29;
               case 61 -> 12;
               case 62 -> 14;
               default -> 13;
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

   public static String m$$5Cv4Ec1pHMLa2BbiElwPevJEYAj5xRK0eCpoOSgDvvwdOi0aGM79VxMMAxRFF8dbUOwrX3vBMR2TLUiQawX6tRaAyWH7nDotT(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{81, -104, -46, 67, -22, 56, -123, -73, 112, 85, -119};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 11];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public boolean m$$3p7t07HFfQhhPeIzo51Vrab0JGrwd73SFr7EoQwxr1Mfye8wukWbKzL1WDMjaVxhZRFes7nnqRkUFwpugSRswrnx4a7uuTY3T(int var1) {
      return a<"u">(
         this.m$$Mf9n5D0hPRHoBhhOmaGXmnruuTn8sYZSX0NzU6ku5U2M6Hpr4qZRJSbXvTql6c8hzfuGbXJTjjICXICq6qnAaivTiqNNtJfKo,
         a<"ù">(var1, 1122826219852316L),
         952188309937073L
      );
   }

   public static m$$mnZejGOgCQYU2UIr4G6zPn0WzKvUzmyvVEY33Zan33t8dwg5r63MqjTB3q8GgNLbNWtL0Mh0CRAgyXiNYIy3BaHF3R6LysHr4 m$$RNsrWst7yAKMYKwpXYjjrYCF7BTC277WfK5cGU0p9qBzCp4ZE7ez02R6bq1lqp6vFKFlaek80XCHYdJ6DBOGMVriozri7vyQG(
      int var0
   ) {
      for (m$$mnZejGOgCQYU2UIr4G6zPn0WzKvUzmyvVEY33Zan33t8dwg5r63MqjTB3q8GgNLbNWtL0Mh0CRAgyXiNYIy3BaHF3R6LysHr4 var4 : a<"ù">(1027598607920224L)) {
         try {
            if (a<"u">(var4, var0, 780326085686443L)) {
               return var4;
            }
         } catch (IllegalArgumentException var5) {
            throw a(var5);
         }
      }

      throw new IllegalArgumentException(a(12382, -4406));
   }
}
