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
import me.mioclient.m..AwsNiv9iA8itUPdTlLWesJhrdQCmL2EYWRrBQIdkQaiL5mWESEIZ7BF4gpdKmD0bAT5uYQ0cX7AFN4LYYAEo6sCndjuCL73C5;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import net.minecraft.text.Text;

enum m$$6XfEwkwxHDwAkgNvm5FxEdkdXwCQ6hp5MWDXjt9xbqpsouBGhbk0zB7treCXRPFAm3E44BEZdb72xwpzJQOBEGn5IV5lMEc3q$1 {
   public static final String[] c;
   public static final String[] d;
   public static final Object[] e = new Object[9];
   public static final String[] h = new String[9];

   public m$$6XfEwkwxHDwAkgNvm5FxEdkdXwCQ6hp5MWDXjt9xbqpsouBGhbk0zB7treCXRPFAm3E44BEZdb72xwpzJQOBEGn5IV5lMEc3q$1(String var3) {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      d();
      String[] var5 = new String[2];
      int var3 = 0;
      String var2;
      int var4 = (var2 = (String).m$$NONe1USdzYISn5jO0R8awjtbhRk5P8e73QpqiTr3wjmv60Watnb0D1aZYITRG3ATrePVulIjkePMgVgG8pwNJtwVQ8yfO39e8<"khGcOj6QtZwTbB1gPkGC",1595589173>())
         .length();
      char var1 = 6;
      int var0 = -1;

      while (true) {
         char[] var10002;
         label38: {
            char[] var10003 = var2.substring(++var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 88;
            var10002 = var10003;
            int var8 = var10004;
            byte var16;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var16 = 88;
               var10006 = var6;
            } else {
               var13 = 88;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label38;
               }

               var10005 = var10003;
               var16 = 88;
               var10006 = var6;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                  case 0 -> 59;
                  case 1 -> 57;
                  case 2 -> 68;
                  case 3 -> 91;
                  case 4 -> 59;
                  case 5 -> 86;
                  default -> 72;
               });
               var6++;
               if (var13 == 0) {
                  var10006 = var13;
                  var10005 = var10002;
                  var16 = var13;
               } else {
                  if (var8 <= var6) {
                     break;
                  }

                  var10005 = var10002;
                  var16 = var13;
                  var10006 = var6;
               }
            }
         }

         String var15 = new String(var10002).intern();
         byte var10 = -1;
         var5[var3++] = var15;
         if ((var0 += var1) >= var4) {
            c = var5;
            d = new String[2];
            return;
         }

         var1 = var2.charAt(var0);
      }
   }

   public static String b(int var0, int var1) {
      int var2 = (var0 ^ 12987) & 65535;
      if (d[var2] == null) {
         char[] var3 = c[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 85;
            case 1 -> 138;
            case 2 -> 113;
            case 3 -> 39;
            case 4 -> 230;
            case 5 -> 59;
            case 6 -> 124;
            case 7 -> 241;
            case 8 -> 249;
            case 9 -> 96;
            case 10 -> 95;
            case 11 -> 100;
            case 12 -> 28;
            case 13 -> 200;
            case 14 -> 221;
            case 15 -> 244;
            case 16 -> 86;
            case 17 -> 147;
            case 18 -> 213;
            case 19 -> 199;
            case 20 -> 56;
            case 21 -> 167;
            case 22 -> 184;
            case 23 -> 73;
            case 24 -> 238;
            case 25 -> 237;
            case 26 -> 9;
            case 27 -> 44;
            case 28 -> 168;
            case 29 -> 17;
            case 30 -> 239;
            case 31 -> 94;
            case 32 -> 34;
            case 33 -> 81;
            case 34 -> 165;
            case 35 -> 198;
            case 36 -> 172;
            case 37 -> 23;
            case 38 -> 169;
            case 39 -> 13;
            case 40 -> 183;
            case 41 -> 242;
            case 42 -> 206;
            case 43 -> 225;
            case 44 -> 193;
            case 45 -> 174;
            case 46 -> 170;
            case 47 -> 48;
            case 48 -> 47;
            case 49 -> 177;
            case 50 -> 61;
            case 51 -> 2;
            case 52 -> 32;
            case 53 -> 84;
            case 54 -> 212;
            case 55 -> 14;
            case 56 -> 109;
            case 57 -> 153;
            case 58 -> 82;
            case 59 -> 163;
            case 60 -> 41;
            case 61 -> 202;
            case 62 -> 233;
            case 63 -> 154;
            case 64 -> 151;
            case 65 -> 190;
            case 66 -> 158;
            case 67 -> 58;
            case 68 -> 139;
            case 69 -> 207;
            case 70 -> 54;
            case 71 -> 16;
            case 72 -> 231;
            case 73 -> 121;
            case 74 -> 254;
            case 75 -> 179;
            case 76 -> 222;
            case 77 -> 6;
            case 78 -> 211;
            case 79 -> 114;
            case 80 -> 181;
            case 81 -> 68;
            case 82 -> 72;
            case 83 -> 10;
            case 84 -> 93;
            case 85 -> 50;
            case 86 -> 117;
            case 87 -> 137;
            case 88 -> 49;
            case 89 -> 143;
            case 90 -> 194;
            case 91 -> 252;
            case 92 -> 52;
            case 93 -> 21;
            case 94 -> 210;
            case 95 -> 5;
            case 96 -> 29;
            case 97 -> 205;
            case 98 -> 227;
            case 99 -> 98;
            case 100 -> 101;
            case 101 -> 92;
            case 102 -> 35;
            case 103 -> 104;
            case 104 -> 125;
            case 105 -> 122;
            case 106 -> 142;
            case 107 -> 134;
            case 108 -> 126;
            case 109 -> 133;
            case 110 -> 70;
            case 111 -> 116;
            case 112 -> 62;
            case 113 -> 160;
            case 114 -> 19;
            case 115 -> 219;
            case 116 -> 51;
            case 117 -> 182;
            case 118 -> 220;
            case 119 -> 214;
            case 120 -> 224;
            case 121 -> 69;
            case 122 -> 33;
            case 123 -> 112;
            case 124 -> 4;
            case 125 -> 71;
            case 126 -> 120;
            case 127 -> 15;
            case 128 -> 255;
            case 129 -> 65;
            case 130 -> 204;
            case 131 -> 229;
            case 132 -> 80;
            case 133 -> 188;
            case 134 -> 40;
            case 135 -> 99;
            case 136 -> 185;
            case 137 -> 209;
            case 138 -> 25;
            case 139 -> 63;
            case 140 -> 26;
            case 141 -> 97;
            case 142 -> 111;
            case 143 -> 150;
            case 144 -> 30;
            case 145 -> 123;
            case 146 -> 60;
            case 147 -> 8;
            case 148 -> 22;
            case 149 -> 76;
            case 150 -> 83;
            case 151 -> 89;
            case 152 -> 243;
            case 153 -> 7;
            case 154 -> 140;
            case 155 -> 173;
            case 156 -> 90;
            case 157 -> 161;
            case 158 -> 148;
            case 159 -> 127;
            case 160 -> 27;
            case 161 -> 130;
            case 162 -> 136;
            case 163 -> 87;
            case 164 -> 152;
            case 165 -> 88;
            case 166 -> 223;
            case 167 -> 189;
            case 168 -> 253;
            case 169 -> 208;
            case 170 -> 171;
            case 171 -> 247;
            case 172 -> 245;
            case 173 -> 164;
            case 174 -> 0;
            case 175 -> 248;
            case 176 -> 119;
            case 177 -> 191;
            case 178 -> 156;
            case 179 -> 128;
            case 180 -> 12;
            case 181 -> 201;
            case 182 -> 106;
            case 183 -> 57;
            case 184 -> 176;
            case 185 -> 149;
            case 186 -> 53;
            case 187 -> 180;
            case 188 -> 131;
            case 189 -> 102;
            case 190 -> 1;
            case 191 -> 105;
            case 192 -> 203;
            case 193 -> 236;
            case 194 -> 250;
            case 195 -> 132;
            case 196 -> 91;
            case 197 -> 141;
            case 198 -> 159;
            case 199 -> 216;
            case 200 -> 135;
            case 201 -> 166;
            case 202 -> 107;
            case 203 -> 3;
            case 204 -> 11;
            case 205 -> 196;
            case 206 -> 20;
            case 207 -> 215;
            case 208 -> 31;
            case 209 -> 192;
            case 210 -> 64;
            case 211 -> 162;
            case 212 -> 187;
            case 213 -> 103;
            case 214 -> 195;
            case 215 -> 37;
            case 216 -> 235;
            case 217 -> 228;
            case 218 -> 108;
            case 219 -> 45;
            case 220 -> 18;
            case 221 -> 55;
            case 222 -> 74;
            case 223 -> 251;
            case 224 -> 36;
            case 225 -> 66;
            case 226 -> 38;
            case 227 -> 240;
            case 228 -> 24;
            case 229 -> 232;
            case 230 -> 146;
            case 231 -> 226;
            case 232 -> 145;
            case 233 -> 118;
            case 234 -> 234;
            case 235 -> 75;
            case 236 -> 46;
            case 237 -> 175;
            case 238 -> 110;
            case 239 -> 217;
            case 240 -> 79;
            case 241 -> 43;
            case 242 -> 157;
            case 243 -> 178;
            case 244 -> 155;
            case 245 -> 246;
            case 246 -> 144;
            case 247 -> 42;
            case 248 -> 218;
            case 249 -> 186;
            case 250 -> 77;
            case 251 -> 129;
            case 252 -> 197;
            case 253 -> 67;
            case 254 -> 115;
            default -> 78;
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

         d[var2] = new String(var3).intern();
      }

      return d[var2];
   }

   public static Class n(long var0) {
      Class var3 = null;
      int var2 = m(var0);
      Object var4 = e[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(h[var2]);
            e[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   public static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   public static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   public static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 202 && var6 != 248 && var6 != 'R' && var6 != 'T') {
            var9 = p(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'I') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'r') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = o(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 202) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 248) {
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

   public static void d() {
      e[0] = "<\\JS\u001f#<\\]\u000f\u0013,&\u0017]\u0011\u00139!f\rLB";
      e[1] = "y:sVH9y:d\nD6cqd\u0014D#d\u00004J\u0015";
      e[2] = "\u0002\u0012]\"|u\t\u001dLm\u0001m\u001a\u001aE$";
      e[3] = "^A]\u0005$\u0012^AJY(\u001dD\nJG(\bC{\u001b\u001e\u007fJ";
      e[4] = "my\u0010\u001aAXmy\u0007FMWw2\u0007XMBpCQ\u0006\u0019\u0001";
      e[5] = "rd\u0001\u0015a\u001fyk\u0010Z\u0000\u0011r`\u0014\u0000";
      e[6] = ":WJ|f\u0003:\r^\u0002fP\u007fWAnT\u0004>\u000b\u0016\u0002:\u0003`K\u001f{:Ay\u000b&";
      e[7] = "HoLVC%H-U\u0016z9\u001c-OM\u0016\u000bHo\u0010\u0014ze\b5C\u0010\u0006$\u00101\u0017*";
      e[8] = "<C$sSYlHst9Ek[z/Uw:\u001c&w\u0001 ?^~$\u0003\\~Fzp9\u001azH{)A^eL*H";
   }

   public static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            "me/mioclient/m$$6XfEwkwxHDwAkgNvm5FxEdkdXwCQ6hp5MWDXjt9xbqpsouBGhbk0zB7treCXRPFAm3E44BEZdb72xwpzJQOBEGn5IV5lMEc3q$1"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static int m(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (h[var2] != null) {
         return var2;
      } else {
         Object var3 = e[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 39;
               case 1 -> 7;
               case 2 -> 14;
               case 3 -> 45;
               case 4 -> 47;
               case 5 -> 22;
               case 6 -> 54;
               case 7 -> 25;
               case 8 -> 42;
               case 9 -> 5;
               case 10 -> 44;
               case 11 -> 1;
               case 12 -> 17;
               case 13 -> 59;
               case 14 -> 28;
               case 15 -> 24;
               case 16 -> 57;
               case 17 -> 41;
               case 18 -> 27;
               case 19 -> 31;
               case 20 -> 26;
               case 21 -> 9;
               case 22 -> 30;
               case 23 -> 11;
               case 24 -> 33;
               case 25 -> 63;
               case 26 -> 34;
               case 27 -> 16;
               case 28 -> 61;
               case 29 -> 3;
               case 30 -> 18;
               case 31 -> 55;
               case 32 -> 23;
               case 33 -> 38;
               case 34 -> 37;
               case 35 -> 58;
               case 36 -> 62;
               case 37 -> 36;
               case 38 -> 12;
               case 39 -> 21;
               case 40 -> 43;
               case 41 -> 48;
               case 42 -> 29;
               case 43 -> 56;
               case 44 -> 8;
               case 45 -> 60;
               case 46 -> 40;
               case 47 -> 50;
               case 48 -> 10;
               case 49 -> 19;
               case 50 -> 52;
               case 51 -> 0;
               case 52 -> 6;
               case 53 -> 13;
               case 54 -> 51;
               case 55 -> 35;
               case 56 -> 20;
               case 57 -> 32;
               case 58 -> 46;
               case 59 -> 49;
               case 60 -> 4;
               case 61 -> 15;
               case 62 -> 53;
               default -> 2;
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

            h[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static Field o(long var0) {
      int var2 = m(var0);
      Object var3 = e[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = h[var2];
         int var5 = var4.indexOf(8);
         Class var6 = n(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = n(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = g(var10, var8, var9);
            if (var11 != null) {
               e[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = h(var12[var13], var8, var9);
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
               var10 = n(394433804420914L);
            }
         }
      }
   }

   public static Method p(long var0) {
      int var2 = m(var0);
      Object var3 = e[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = h[var2];
         int var5 = var4.indexOf(8);
         Class var6 = n(Long.parseLong(var4.substring(0, var5), 36));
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
            var13 = n(Long.parseLong(var4.substring(var10, var15), 36));
            if (var14 < var11) {
               var12[var14] = var13;
            }

            var10 = var15 + 1;
         }

         Class var21 = var6;

         while (true) {
            Method var24 = g(var21, var8, var13, var11, var12);
            if (var24 != null) {
               e[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = n(394433804420914L);
               break;
            }
         }

         var21 = var6;

         while (true) {
            Class[] var25;
            if ((var25 = var21.getInterfaces()) != null) {
               for (int var16 = 0; var16 < var25.length; var16++) {
                  Method var17 = h(var25[var16], var8, var13, var11, var12);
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
               var21 = n(394433804420914L);
            }
         }
      }
   }

   public static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   public Text m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      AwsNiv9iA8itUPdTlLWesJhrdQCmL2EYWRrBQIdkQaiL5mWESEIZ7BF4gpdKmD0bAT5uYQ0cX7AFN4LYYAEo6sCndjuCL73C5 var1
   ) {
      return d<"r">(
         b(12987, 9659)
            + d<"I">(
               d<"I">(m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge, 490309642297063L), 497420686148327L
            )
            + b(12986, -16660),
         630245469594816L
      );
   }

   public static String m$$NONe1USdzYISn5jO0R8awjtbhRk5P8e73QpqiTr3wjmv60Watnb0D1aZYITRG3ATrePVulIjkePMgVgG8pwNJtwVQ8yfO39e8(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{126, -96, 95, 69, 56, 29, 62, 73, 59, 77};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 10];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
