package me.mioclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import me.mioclient.m..92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl;
import me.mioclient.m..CJMBtkzetTALNFlOt42e4JEAl3OddaiftiuchJen5PkaOjV01NuV6QgHJa9S0NJleFdab3OrAOeanaqvXjpq4L2rr13aJDSVm;
import me.mioclient.m..VsGnPlMiaRwU6egffgLPoztoFs9ltcxbqpmKM9tVWVAnOLc9RDaxZHNvjn5CEU4F9uYfzG3TwY6d1bvC06AbuPljluzwD2TnR;
import me.mioclient.m..ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import me.mioclient.m..mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
import me.mioclient.m..wTto4V8J3MvFrGV8vQpdCA8fakkqiC9SKBFkVxdbEVyMWacyrCZbZ3idim5BonNxGRek9CJeWZQ3mLVaVgIKQbQ22E2wvIuyf;
import net.minecraft.util.InvalidIdentifierException;

enum m$$v0LuFswFKQSjXtMCGtrAVQ8FU1mS3wOgcAMnRVV2dc7usGG9qPXQwUcgmJ0Oqrezxi8gDPdDQtOfNCOkrMEdPHBkFRT8Pcknm$3 {
   public static final String c;
   public static final long[] d;
   public static final Integer[] f;
   public static final Object[] g = new Object[32];
   public static final String[] j = new String[32];

   public m$$v0LuFswFKQSjXtMCGtrAVQ8FU1mS3wOgcAMnRVV2dc7usGG9qPXQwUcgmJ0Oqrezxi8gDPdDQtOfNCOkrMEdPHBkFRT8Pcknm$3(String var3) {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      b();
      char[] var10003 = (String).m$$LPmoTOE33sRulJVkQtxxMoB4ibHoyTOd5SG9sUvJVy2TaCa75sEBRZOgRi3z3idGuhVSA5nxMTtBK3EczfQtzXLMjEtimNokt<"htQ4D0LPRdDdF8FzQ3zM",1092655933>()
         .toCharArray();
      int var10004 = var10003.length;
      int var8 = 0;
      byte var25 = 15;
      char[] var10002 = var10003;
      int var16 = var10004;
      char[] var31;
      byte var37;
      int var10005;
      char var10006;
      byte var10007;
      if (var10004 <= 1) {
         var31 = var10003;
         var10005 = var8;
         char var10008 = var10003[var8];
         var10007 = 15;
         var10006 = var10008;
         switch (var8 % 7) {
            case 0:
               var37 = 48;
               break;
            case 1:
               var37 = 44;
               break;
            case 2:
               var37 = 77;
               break;
            case 3:
               var37 = 38;
               break;
            case 4:
               var37 = 19;
               break;
            case 5:
               var37 = 92;
               break;
            default:
               var37 = 33;
         }
      } else {
         var25 = 15;
         var16 = var10004;
         if (var10004 <= var8) {
            String var29 = new String(var10003).intern();
            int var21 = -1;
            c = var29;
            long var9 = 467813259857030097L;
            long[] var14 = new long[2];
            int var11 = 0;
            String var12;
            int var13 = (var12 = (String).m$$LPmoTOE33sRulJVkQtxxMoB4ibHoyTOd5SG9sUvJVy2TaCa75sEBRZOgRi3z3idGuhVSA5nxMTtBK3EczfQtzXLMjEtimNokt<"YXY0eZpW1VXnIqiKVhTq",1738303772>())
               .length();
            byte var10 = 0;

            do {
               var21 = var10;
               var10 += 8;
               byte[] var15 = var12.substring(var21, var10)
                  .getBytes(
                     (String).m$$LPmoTOE33sRulJVkQtxxMoB4ibHoyTOd5SG9sUvJVy2TaCa75sEBRZOgRi3z3idGuhVSA5nxMTtBK3EczfQtzXLMjEtimNokt<"8lKRgobM9skNaYNmdZhV",2126660150>()
                  );
               var21 = var11++;
               long var35 = (
                     (var15[0] & 255L) << 56
                        | (var15[1] & 255L) << 48
                        | (var15[2] & 255L) << 40
                        | (var15[3] & 255L) << 32
                        | (var15[4] & 255L) << 24
                        | (var15[5] & 255L) << 16
                        | (var15[6] & 255L) << 8
                        | var15[7] & 255L
                  )
                  ^ var9;
               byte var30 = -1;
               var14[var21] = var35;
            } while (var10 < var13);

            d = var14;
            f = new Integer[2];
            return;
         }

         var31 = var10003;
         var10005 = var8;
         char var38 = var10003[var8];
         var10007 = 15;
         var10006 = var38;
         switch (var8 % 7) {
            case 0:
               var37 = 48;
               break;
            case 1:
               var37 = 44;
               break;
            case 2:
               var37 = 77;
               break;
            case 3:
               var37 = 38;
               break;
            case 4:
               var37 = 19;
               break;
            case 5:
               var37 = 92;
               break;
            default:
               var37 = 33;
         }
      }

      while (true) {
         var31[var10005] = (char)(var10006 ^ var10007 ^ var37);
         var8++;
         if (var25 == 0) {
            var31 = var10002;
            var10005 = var25;
            char var40 = var10002[var25];
            var10007 = var25;
            var10006 = var40;
            switch (var8 % 7) {
               case 0:
                  var37 = 48;
                  break;
               case 1:
                  var37 = 44;
                  break;
               case 2:
                  var37 = 77;
                  break;
               case 3:
                  var37 = 38;
                  break;
               case 4:
                  var37 = 19;
                  break;
               case 5:
                  var37 = 92;
                  break;
               default:
                  var37 = 33;
            }
         } else {
            if (var16 <= var8) {
               String var27 = new String(var10002).intern();
               int var18 = -1;
               c = var27;
               long var0 = 467813259857030097L;
               long[] var6 = new long[2];
               int var3 = 0;
               String var4;
               int var5 = (var4 = (String).m$$LPmoTOE33sRulJVkQtxxMoB4ibHoyTOd5SG9sUvJVy2TaCa75sEBRZOgRi3z3idGuhVSA5nxMTtBK3EczfQtzXLMjEtimNokt<"YXY0eZpW1VXnIqiKVhTq",1738303772>())
                  .length();
               byte var2 = 0;

               do {
                  var18 = var2;
                  var2 += 8;
                  byte[] var7 = var4.substring(var18, var2)
                     .getBytes(
                        (String).m$$LPmoTOE33sRulJVkQtxxMoB4ibHoyTOd5SG9sUvJVy2TaCa75sEBRZOgRi3z3idGuhVSA5nxMTtBK3EczfQtzXLMjEtimNokt<"8lKRgobM9skNaYNmdZhV",2126660150>()
                     );
                  var18 = var3++;
                  long var34 = (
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
                  byte var28 = -1;
                  var6[var18] = var34;
               } while (var2 < var5);

               d = var6;
               f = new Integer[2];
               return;
            }

            var31 = var10002;
            var10005 = var8;
            char var39 = var10002[var8];
            var10007 = var25;
            var10006 = var39;
            switch (var8 % 7) {
               case 0:
                  var37 = 48;
                  break;
               case 1:
                  var37 = 44;
                  break;
               case 2:
                  var37 = 77;
                  break;
               case 3:
                  var37 = 38;
                  break;
               case 4:
                  var37 = 19;
                  break;
               case 5:
                  var37 = 92;
                  break;
               default:
                  var37 = 33;
            }
         }
      }
   }

   public static int e(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (j[var2] != null) {
         return var2;
      } else {
         Object var3 = g[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 18;
               case 1 -> 31;
               case 2 -> 15;
               case 3 -> 29;
               case 4 -> 42;
               case 5 -> 17;
               case 6 -> 50;
               case 7 -> 13;
               case 8 -> 36;
               case 9 -> 32;
               case 10 -> 14;
               case 11 -> 61;
               case 12 -> 6;
               case 13 -> 1;
               case 14 -> 57;
               case 15 -> 55;
               case 16 -> 33;
               case 17 -> 8;
               case 18 -> 62;
               case 19 -> 60;
               case 20 -> 48;
               case 21 -> 5;
               case 22 -> 4;
               case 23 -> 20;
               case 24 -> 54;
               case 25 -> 46;
               case 26 -> 0;
               case 27 -> 19;
               case 28 -> 40;
               case 29 -> 37;
               case 30 -> 9;
               case 31 -> 43;
               case 32 -> 34;
               case 33 -> 2;
               case 34 -> 51;
               case 35 -> 27;
               case 36 -> 7;
               case 37 -> 47;
               case 38 -> 12;
               case 39 -> 49;
               case 40 -> 22;
               case 41 -> 63;
               case 42 -> 23;
               case 43 -> 24;
               case 44 -> 11;
               case 45 -> 21;
               case 46 -> 58;
               case 47 -> 28;
               case 48 -> 30;
               case 49 -> 52;
               case 50 -> 26;
               case 51 -> 3;
               case 52 -> 39;
               case 53 -> 10;
               case 54 -> 35;
               case 55 -> 53;
               case 56 -> 16;
               case 57 -> 25;
               case 58 -> 41;
               case 59 -> 56;
               case 60 -> 45;
               case 61 -> 38;
               case 62 -> 59;
               default -> 44;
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

            j[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static void b() {
      g[0] = "_.S\u0005u<S&RN<4O.P\u0005X S/{Gw>Y/J";
      g[1] = "\u0016\u000b=J\u0006O\u001a\u0003<\u0001OG\u0006\u000b>J+S\u001a\n\u001f\u0006\u000bE\u0016\u0010";
      g[2] = "W\f\u0014\u001b5\u0017Y\u0005S\u00132\f\u0014\u0004\u001eR+,N\u0006\u000e d2\t$L0.?lQL',\u001cy(\u0002\u0010=\u0013Q\u0018S5e+q+|\u001d\n\u0000^\u000b\u007f %5m\bY\u000f.;`\u000b`E5\u001cS\u0004\u000f43\u0016t\u0011}$9\u0013\u0003*p\u0013\u000b\"kZW:\n\u0019l\u000es=\r\u001ak[\b3n\u000fL O\u000f:";
      g[3] = "\u0000;\u001c]u\u0001\u001e3\u0006\u0012=\u0001\u00049\u001eU4\u001aD\n\u0018Y?\u001d\t;\u001eY";
      g[4] = void.class;
      j[4] = "java/lang/Void";
      g[5] = "\fc'8e\u007f\u0012k=w\u0002~\u0003p0-$x";
      g[6] = boolean.class;
      j[6] = "java/lang/Boolean";
      g[7] = "\u0015u\u0019\u0013\u0003;\u001b|^\u001b\u0004 V}\u0013ZZf0fD/\u0005\u0000\u000e|Y\u0007\u000e\u0006.Y`M\\\u00107v\u00017\u0002:7v^\u001a>d@H@\u000f\r\u0010(@t$X\u0003\fw\\\u001b\t!O\"\u000f)\r ,}\u000eF\u000b%Av}-9\u0000-Gy*$\u0005\u0010}[9_:Ncp\u0019[\f\u0013fnK!`<ye1\u001b";
      g[8] = "4?\u001dJx\u0006?0\f\u0005\u0005\u001e,7\u0005L";
      g[9] = "g\u0015~$\u0005.i\u001c9,\u00025$\u001dtmU\bB\u00158\u0002\u000b3d7c\u001a[\rI'd<\u001f\u0004K\u001b%\u000f6w<\u001df$^roG4\u0013\u000f$N9(\u00005pc\u0011\u0014\u001858ZA%\u001d\u001f.\\H?q\r\u00153\u0017\u001e$+sO2\byX2z@\u0007,Z\u000eB8>\u001f5x}41{\u000b\"m\u0007\u00069&";
      g[10] = "(f/fBR6n5)/H.k<d\u0018N-i";
      g[11] = "S3\u00118L\u000e]:V0K\u0015\u0010;\u001bqH\u0006TaS\u001ab\u000b\\8o>B$s7]\u0014@\rv\"n\u001dM\rp\u0005t8\u0011\u0013|aZ%u\u000eY<y3H\t]\u0012l$\u0010%Q>\t\u0003vX\u0006\u0012Q\u0006\u001d\u000bI\u0002JbCP\u0007g{:lUK`M1M\u0012M.N-q\u0007K\u0014q$}\u0018w5V\u0013\u0010";
      g[12] = int.class;
      j[12] = "java/lang/Integer";
      g[13] = "\u001a|_apq\u0014u\u0018iwjYtU(Cq\u0002p$JrfFa\tji\\4o$[Q*8})n*o\r(Gc~z#T5ht-Cs#hUQ\u001fk\u0013XJf-C\u0005ixZ'l@Da(AC$yc{3h:N^d\u0015M!tP,9X\u0012~tdAP<JHi&m\u0010KT";
      g[14] = "\u0019\b;yq\u001e\u0007\u0000!6\u0013\u0002\u0000\u001d";
      g[15] = "\u0012:\u001ed\u00065\u00195\u000f+g;\u0012>\u000bq";
      g[16] = "4'{\u0012HJ:.<\u001aOQw/q[CFn: \u0019\u0011Pl5\u0013\u0010Em,3\u0011\u0012m_\r\r\u0012\t\u0015`\n{\u00049pia%\u0001.nm\u001d8#\u000bIP\u000et\u001bKJ_\u0016+\u0016NpD\u000b0\r+wF`'f0bM?\u00138\u001bkW(\u0017gHK_1\u0010\u0013<PD*r\u001d8U`#2d'\u0012";
      g[17] = "#}BM'N-t\u0005E U`uH\u00048\u0011\u0002m*S9g\u0005I?J\u0016U\u0003[+T<`\u0018ITf\u001b\u0010#K_W\u0001F-Y!N\u001cw\u0018*\bCyT=_+\u0019?q\u0016I\u001bu-F#R\\o?S+b\u0014IvF\nH\bd\u001fU\u0001~\"c\u0001J<U)D\u001ei\fs*r\u001a\u0019\u001e{\u0007N#";
      g[18] = ":\u0000\u001eZ\u001c\u0019eG\u0016\bp\u001ah\u00014\f\u0000\u0006\u0001F\t\nJ\u0004g\u0002\b\\Lz";
      g[19] = "\u001a{q\u0016?|Z\"(\u0018Pi@\u00064\u001c6\u0015Au B*m@y({";
      g[20] = "(\u000eGA'onI^1>c<1\u001c\u000eipa[S\u000f'sPW\u0013^nu(V\u001fVW4nWFRfc?C^1";
      g[21] = "*8]x4\u007f+4UA!j0@I\u00035`*NX##l0\tJ~+w<i\f92\u0007";
      g[22] = "\"\u000f\u0015GX%\"\u001d\u0016A\")q\u00115PM'g\u0011\u0015L\"y']\u001d\u0001D~rP\u0012=";
      g[23] = "\u001b9'E\u0013\u0001H.k\u0000n\u0006\bo\u0006@SZa\"\u0016v2\bC\u0018\u0018R\u00139~\u0006\u001eU\b\u001cv\u001a6RU&i\"5\\R\u0001~y\u0016`\u0016_\u0014.ds\u001f,}\t\u001cZ4\u0012Z\u001c\u0016rV\u000e]\"\u0003G\u001f\u001f\u0019\f'u\u0015\u001cy1j\u0006\n N|:[\t_\u001c\tk}4\u0007O15e\u001e\u001em\u0000j8^\u0012V>5QT\u0003\u001c(Z\u0004\u0015\b\u001e=<@\u0014^\u0018C";
      g[24] = "\u001c\u001b/[\u0004^\u001c\u00194X9\r@\n\u001e\u0003_\fL\u0019\u0013\r\\\u000f-HjZFSG\u0007k\u0014Eb";
      g[25] = "A:vrSu\u0012-:7.x\u0013<@hHy\u001f/MfKz~~41Q&\u001415\u007fR\u0017";
      g[26] = "g;>\u001c~\u0000g9%\u001fCS;*\u001eN,]-*>RC\f'$9L*\u00066n/#*\u0000&i\"E!G1'D";
      g[27] = ". HOYoqg@\u001d5jx*Xt\\c$c\u0019\f\fk$k$";
      g[28] = "y7>hOfx(>p=q?x-dL{^\u0004dCL[oo\u0001}DK(d9yXk#\b\u0014fTm*\u001e2xzeW\u001dd{\u0003DZ>!I|s~\u001fd_\u0007D#+\u0002)Yx}\u0005$!_*q+0#avi=d]my,+\u0002KyY^=-`F*u\u001fgI\rK\"\u001ao\u0019E+v$/y\u0003loTcbV.m2'c\u0000(\u0013";
      g[29] = "mjf{tn,bgt\u000bbx<\u007fhzh\u0019@6OzH(+SqrXo kunxdLFjb~mZ`tLv\u0010Y6w5W\u001dzsEJ`9[6S1WdoP%ok:Av-i96ob/We.y6Q[jkoPGOJ\u0019y\u007flp92[5E;Xe^=\u0015s81`}u5\u007f(\u00107tmg5y}+l{T+3sode|bgw\u0007";
      g[30] = "(\u001d\u00064`Z{H\u001c$\u0006Zo]#u9e9K\u0019#de(\u0014#\u00048f#)\f\u001d}[\u001379\u0003{Q<\r;,I}\fA\"\u001fm_\u0002?,$YO'J\u001e\bfxy ,7}v877\u0013GV\u0019:\u0017+yn\u001c\f\u001f\u000bWP\u001c\u001d@0KB|O8!{\u007f$322M[y1\u001dM~\u0000&\u0001\u000e-8G?qEs`[ @\u0012\"tCC";
      g[31] = "\u0000>i5>g\u000by~{X`\u0015occ$f\u0013\u0002\"p4:\u0005a}7<hi";
   }

   public static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            "me/mioclient/m$$v0LuFswFKQSjXtMCGtrAVQ8FU1mS3wOgcAMnRVV2dc7usGG9qPXQwUcgmJ0Oqrezxi8gDPdDQtOfNCOkrMEdPHBkFRT8Pcknm$3"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 234 && var6 != 194 && var6 != 192 && var6 != 252) {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 254) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 224) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 234) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 194) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 192) {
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

   public static InvalidIdentifierException b(InvalidIdentifierException var0) {
      return var0;
   }

   public static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   public static Method h(long var0) {
      int var2 = e(var0);
      Object var3 = g[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = j[var2];
         int var5 = var4.indexOf(8);
         Class var6 = f(Long.parseLong(var4.substring(0, var5), 36));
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
            var13 = f(Long.parseLong(var4.substring(var10, var15), 36));
            if (var14 < var11) {
               var12[var14] = var13;
            }

            var10 = var15 + 1;
         }

         Class var21 = var6;

         while (true) {
            Method var24 = c(var21, var8, var13, var11, var12);
            if (var24 != null) {
               g[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = f(1061445123862029L);
               break;
            }
         }

         var21 = var6;

         while (true) {
            Class[] var25;
            if ((var25 = var21.getInterfaces()) != null) {
               for (int var16 = 0; var16 < var25.length; var16++) {
                  Method var17 = d(var25[var16], var8, var13, var11, var12);
                  if (var17 != null) {
                     g[var2] = var17;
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
               var21 = f(1061445123862029L);
            }
         }
      }
   }

   public static Class f(long var0) {
      Class var3 = null;
      int var2 = e(var0);
      Object var4 = g[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(j[var2]);
            g[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   public static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   public static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   public static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2272;
      if (f[var3] == null) {
         f[var3] = (int)(d[var3] ^ var1);
      }

      return f[var3];
   }

   public static Field g(long var0) {
      int var2 = e(var0);
      Object var3 = g[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = j[var2];
         int var5 = var4.indexOf(8);
         Class var6 = f(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = f(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = c(var10, var8, var9);
            if (var11 != null) {
               g[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = d(var12[var13], var8, var9);
                  if (var11 != null) {
                     g[var2] = var11;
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
               var10 = f(1061445123862029L);
            }
         }
      }
   }

   public JsonElement toJson() {
      JsonObject var1 = new JsonObject();
      b<"þ">(this, var1, 2137255262887654L);
      Iterator var2 = b<"þ">(
         (List)b<"þ">(
            92ZtWGBaLVSHRTL3hRebU1Mh7KniNUhcuCHIy1xIZyWqHPWE9vtxX6rWoK8rVWEEhBWksGicrQlQ5r2KIByJLaYGV3F2fyqGl.m$$pjpeQua4PAB6Zbpcv5B1EK6PACkuUkszPZ6igJ4EheKtCpGOS5rhssN6LeWpAJuyJeZRtolTY1xU3jouBuH7hlh4UdEG0zCIQ,
            1575630738053978L
         ),
         2234703558737590L
      );

      while (b<"þ">(var2, 1311719823509385L)) {
         ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM var3 = (ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM)b<"þ">(
            var2, 1968469059450032L
         );

         try {
            if (var3 instanceof VsGnPlMiaRwU6egffgLPoztoFs9ltcxbqpmKM9tVWVAnOLc9RDaxZHNvjn5CEU4F9uYfzG3TwY6d1bvC06AbuPljluzwD2TnR) {
               continue;
            }
         } catch (InvalidIdentifierException var9) {
            throw b(var9);
         }

         JsonObject var4 = new JsonObject();
         JsonObject var5 = new JsonObject();
         Iterator var6 = b<"þ">(b<"þ">(var3, a(11572, 4001527644767692245L), 1877619518779723L), 2234703558737590L);

         while (b<"þ">(var6, 1311719823509385L)) {
            mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5 var7 = (mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5)b<"þ">(
               var6, 1968469059450032L
            );
            if (var7 instanceof CJMBtkzetTALNFlOt42e4JEAl3OddaiftiuchJen5PkaOjV01NuV6QgHJa9S0NJleFdab3OrAOeanaqvXjpq4L2rr13aJDSVm) {
               try {
                  if (b<"þ">(var7, a(2032, 2542899104167431952L), 1687507680299287L)) {
                     continue;
                  }
               } catch (InvalidIdentifierException var10) {
                  throw b(var10);
               }

               b<"þ">(var5, b<"þ">(var7, 1825176711075752L), b<"þ">(var7, 1348338077366583L), 1419729477711638L);
            }
         }

         try {
            b<"þ">(var4, c, var5, 1419729477711638L);
            if (!b<"à">(var4, 2011968016509628L)) {
               b<"þ">(var1, b<"þ">(var3, 1704319246296839L), var4, 1419729477711638L);
            }
         } catch (InvalidIdentifierException var8) {
            throw b(var8);
         }
      }

      return var1;
   }

   public void fromJson(JsonElement var1) {
      b<"þ">(
         wTto4V8J3MvFrGV8vQpdCA8fakkqiC9SKBFkVxdbEVyMWacyrCZbZ3idim5BonNxGRek9CJeWZQ3mLVaVgIKQbQ22E2wvIuyf.m$$urlp8zak6sgmAMc2ctdG4dOGVUBLKZb1qa9MIVhqvjZ7Q3xeQUIgIWVAximw2eGIdLS0emhil4NhaPxSYaeaypqZndM8Ic2go,
         b<"þ">(var1, 1541964804958104L),
         (Predicate<ZouiUFkx1xxfpBCvUWH4OdXb3qz16ogdTMDdm34jRdLOhrbTSxZZteaDPu1Hx66ZUuzeDqKBGzbTPxI2NAcrmz6IMFQwQtaGM>)var0 -> false,
         2075340061821859L
      );
      super.fromJson(var1);
   }

   public static String m$$LPmoTOE33sRulJVkQtxxMoB4ibHoyTOd5SG9sUvJVy2TaCa75sEBRZOgRi3z3idGuhVSA5nxMTtBK3EczfQtzXLMjEtimNokt(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{65, 88, -40, -51, 47, -83, -122, 95, -78, -101};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 10];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
