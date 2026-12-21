package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.List;
import me.mioclient.m..O9VdgwS9wXKP3mnKZ1KdZUVz9Vwj3LdbVtkSdiroNC62Xn4MV8zFUlZfcUhSVlBMxXP8Gewc5Zk9ECiiiMcWUuWhslR9gxNVP;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import net.minecraft.command.EntityDataObject;
import net.minecraft.command.argument.NbtPathArgumentType.NbtPath;
import net.minecraft.nbt.NbtElement;
import net.minecraft.text.MutableText;

public class m$$GIhGSpRdVWAdFJ4HJ1HGp36zhc3vZNqkIjPh1etu0Y5ygNJ9PEv0rK5ISzxjtNzDLEe7yUBPYAmlNocHpH76ReIQCYnVVUhxj
   extends O9VdgwS9wXKP3mnKZ1KdZUVz9Vwj3LdbVtkSdiroNC62Xn4MV8zFUlZfcUhSVlBMxXP8Gewc5Zk9ECiiiMcWUuWhslR9gxNVP {
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final String[] c;
   public static final String[] d;
   public static final Object[] e = new Object[33];
   public static final String[] f = new String[33];

   public m$$GIhGSpRdVWAdFJ4HJ1HGp36zhc3vZNqkIjPh1etu0Y5ygNJ9PEv0rK5ISzxjtNzDLEe7yUBPYAmlNocHpH76ReIQCYnVVUhxj() {
      super(b(25013, 4726));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      e();
      String[] var13 = new String[4];
      int var11 = 0;
      String var10;
      int var12 = (var10 = (String).m$$UVYlG8vwDzZs5gNqX6ulE2VMHHnFTatX4EPDY7HMWlYrqSx4IZGhJKzDIdvR7sy4zgDfXoiDsX8TjVaCpyoccSbOYygdcXbiw<"QuveJhL3gqHVKaxaeeXK",951001885>())
         .length();
      char var9 = 3;
      int var16 = -1;

      label52:
      while (true) {
         byte var10000 = 79;
         String var10001 = var10.substring(++var16, var16 + var9);
         byte var10002 = -1;

         while (true) {
            label47: {
               char[] var36 = var10001.toCharArray();
               int var10004 = var36.length;
               int var14 = 0;
               byte var39 = var10000;
               var30 = var36;
               int var22 = var10004;
               byte var44;
               char[] var48;
               int var10006;
               if (var10004 <= 1) {
                  var48 = var36;
                  var44 = var10000;
                  var10006 = var14;
               } else {
                  var39 = var10000;
                  var22 = var10004;
                  if (var10004 <= var14) {
                     break label47;
                  }

                  var48 = var36;
                  var44 = var10000;
                  var10006 = var14;
               }

               while (true) {
                  var48[var10006] = (char)(var48[var10006] ^ var44 ^ switch (var14 % 7) {
                     case 0 -> 16;
                     case 1 -> 85;
                     case 2 -> 43;
                     case 3 -> 102;
                     case 4 -> 86;
                     case 5 -> 120;
                     default -> 41;
                  });
                  var14++;
                  if (var39 == 0) {
                     var10006 = var39;
                     var48 = var30;
                     var44 = var39;
                  } else {
                     if (var22 <= var14) {
                        break;
                     }

                     var48 = var30;
                     var44 = var39;
                     var10006 = var14;
                  }
               }
            }

            String var41 = new String(var30).intern();
            switch (var10002) {
               case 0:
                  var13[var11++] = var41;
                  if ((var16 += var9) >= var12) {
                     c = var13;
                     d = new String[4];
                     long var6 = 304772060132135031L;
                     long var34 = -3847848251467508472L ^ var6;
                     byte var24 = -1;
                     long var4 = var34;
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = (int)var4;
                     long var2 = 4331417690808568375L;
                     long var35 = 2085598055633963214L ^ var2;
                     byte var25 = -1;
                     long var0 = var35;
                     āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = e<"l">(
                        var0, 1707184170053426L
                     );
                     return;
                  }

                  var9 = var10.charAt(var16);
                  break;
               default:
                  var13[var11++] = var41;
                  if ((var16 += var9) < var12) {
                     var9 = var10.charAt(var16);
                     continue label52;
                  }

                  var12 = (var10 = (String).m$$UVYlG8vwDzZs5gNqX6ulE2VMHHnFTatX4EPDY7HMWlYrqSx4IZGhJKzDIdvR7sy4zgDfXoiDsX8TjVaCpyoccSbOYygdcXbiw<"EkZoGZopVHFD7O5UQeJQ",1460019547>())
                     .length();
                  var9 = '\f';
                  var16 = -1;
            }

            var10000 = 56;
            var10001 = var10.substring(++var16, var16 + var9);
            var10002 = 0;
         }
      }
   }

   public static void e() {
      e[0] = "*J?l{-*J(0w\"0\u0001(.w77pyp&w`L'#e7\u001b\u001dyr/";
      e[1] = "R\u0003\u0010\r\u001b\fY\f\u0001Bf\u0014J\u000b\b\u000b";
      e[2] = "p)'a\u0014!p)0=\u0018.jb0#\u0018;m\u0013azKx";
      e[3] = "<\u00147O1w\"\u001c-\u0000Sk%\u0001";
      e[4] = ")^u\r8S)^bQ4\\3\u0015bO4I4d3\u0016c\u000b";
      e[5] = "\u0013\u00024{f\u001e\u0013\u0002#'j\u0011\tI#9j\u0004\u000e8ug>G";
      e[6] = "Pq\u001d\u001ft\u0018Pq\nCx\u0017J:\n]x\u0002MKZ\u0000/C";
      e[7] = "%\fx\u00073\u0006%\fo[?\t?GoE?\u001c86>\u001dfX";
      e[8] = boolean.class;
      f[8] = "java/lang/Boolean";
      e[9] = "E@47\u0012\fE@#k\u001e\u0003_\u000b#u\u001e\u0016Xzr,NW";
      e[10] = "|V6&sWr_q.tL?^<oSA~a~*\u007f\u007f\"Jw=l[Y|`\u0000-z CA&uJiTT8.BhC-\u0003rzkXp*,R\"P()_Zc}b\u0013c\u000b&ZN<{\tfB(\u0002b\u0000sRR%{\tIPz\u0012Ps!T(*/BVF[\u0004(\u000fW\\a(m";
      e[11] = "\"}}\u0007\n4\"}j[\u0006;86jE\u0006.?G>\u001dQd";
      e[12] = void.class;
      f[12] = "java/lang/Void";
      e[13] = int.class;
      f[13] = "java/lang/Integer";
      e[14] = "\u0000\u0000\u0017M)\u001f\u000b\u000f\u0006\u0002H\u0011\u0000\u0004\u0002X";
      e[15] = "\u0011\u001a,orP\u001f\u0013kguKR\u0012&&zn)\rlJ|nH/7oNQ\u0014\u0017[elM9\rGXRI4FFNrhL-pWr\f\n44x}iO5R0YZH,2XSy\u0013(1Gps)6feZ~.\nr4LW\u00151sqIp\u001dM`vvk\u0019Gzs/N\u0014KsJv";
      e[16] = long.class;
      f[16] = "java/lang/Long";
      e[17] = "&R\u0014V\u001f\u0012/\\\u0017\u001f\\\u001f7T\u001e\u0019\u0016\u0014 OW\u001a\u0007\u0014)Y\u001c\n\\1,I\u001c\n\u0013\u0011\u0004O\u001e\r\u001f\u0018+I;\r\u001b\u0011!X\u000b";
      e[18] = ",E\u0013\u001aMY%K\u0010S\u000eT=C\u0019UD_*XPwO[\"K\u0010P";
      e[19] = "z^C<.asP@umlkXIs'g|C\u0000p6guUK`mOkV[\u007f&`ms[{/j|C";
      e[20] = "Q\u007f0\u0018\u0012c\u0004aah\u0005oHb=\u00047?\u0004>eR`;\r2cTZ~Eg%h\u0005\u007f^r(\tPa\u000f\u0002";
      e[21] = "J+8dI-\u001f5i\u0014^!S65xl}\u0014hl\u0014\u00020\u0016(l-Qq]<R.]&\u0013)l)FtSV";
      e[22] = "y\"\u0000}\f6\"*Y-=)/2_tQ\u001b~u\u0003,\u0006Ly<CnVp27Ty=";
      e[23] = "*\u0000\u0002\u0001RZ&V\u000bR*F{\u0011\u0019\tFt/VI^\u0013#+QC\u000b\u001aLxVI\u0012*";
      e[24] = "\b\u0010Q\u0007\u0007a\u001fLD\u0002;QSX\u001d\u0012\u0003} Hl^q>%N_\u001f]2\u0001Bg-}f\u0018gmYAH\u001bUH'\\Q\"\u0011HZX0\bt\u0016Y\u0006K\u0019FQ#\u007fc]B@\u0001b]\u0002Ir!\nh#Bj_IvRBf\u0018iL$Eg\u0000jD>{\u0014\u0004_H0Ta\u0011A7\u0000\u0012\u007fcQb\u0018O\u0011\u0018^>\u0007R-R^?XCG\u0001Uh\u000b)";
      e[25] = "\u001b,\ri:B\u001c7_)E\u001dZ\u0007\u0002-9\r!tY</GP \u0016.*|";
      e[26] = "F#:\t7&\u0018*5\u0006U:\u0015&$_9\bC`~\u0007m_A&}Fkf\u0012g6RUd\u0014e*\t/?\u001c<z8";
      e[27] = "D*\u0005+b/D%\ty\u00061W6\u0011?w;6JX\u0018w\u001b\u0007!=&\u007f\u000b@*\u0005\"c+KF(=o-BP\u000e#A%?SX 8\u00042p\u001d\u0012G3\u0016QX\u0004<\u0004Ke>rb8\u0015K\u0018zdj\u0019e\fxZ6\u0001sX\u0006V9De>\u0010B\u00196s\u0011;}j\u001dQ[\u00126\u000bJTSB=8DtR8f0\u001d$c}\u007f:\u0001d\u0018{:8\u0012\u001aS)al\u0001p\u000e0`-{";
      e[28] = "]\u000eHZ[-]\u0001D\b?3N\u0012\u0010]}\u0004\u001a\u000fL_y\u001a>\u0006mQn:\u0001\u0006dTZ\t\u000b\u0001O\u000fm\u0007\u0002[Hyb)\u0010LvCP\b\u0013\u007f\\v}7,\u0000MUO-\u0018sS_R=\u0001fwCo+\u001dgr\\B\t\u0004GbOC\u001c\u001dZiqc\u0013 \u0004vMz;\r\u0001\\Mp\f\u0007\u0001w3\u000e3R\u0004DY]8\u0005W.\fF8\u0018@U\n\u0003:\u000b>";
      e[29] = ">}B>i\u00172sD0\u0015\u001e$a\u0011$i\u001e/\f\u00119(H84\u001a\"v\u0001T`K5$\u00169rGf.s";
      e[30] = "=\u0019!~\u001d\u000fv\u00126ivVk\u0017=d\u001ad?Sm>L3=\u0007bmGIf\u000f;=v\bt\u0017 hJC\u007f\u00007\u0003";
      e[31] = "tb/\u00163{?i8\u0001X\"\"l3\f4\u0010u/mZcGv)cRd}3a6\u0014X|=l.\u0000d76{9k";
      e[32] = "'_I\u0012Je D\u001bR54pEmOO a9JD\\g|Y\u001dNN'\u001d";
   }

   public static MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 'D' && var6 != 223 && var6 != 206 && var6 != 'R') {
            var9 = t(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 244) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'l') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = s(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 'D') {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 223) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 206) {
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

   public static Object e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = e(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   public static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            "me/mioclient/m$$GIhGSpRdVWAdFJ4HJ1HGp36zhc3vZNqkIjPh1etu0Y5ygNJ9PEv0rK5ISzxjtNzDLEe7yUBPYAmlNocHpH76ReIQCYnVVUhxj"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static Field i(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   public static Method i(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   public static String b(int var0, int var1) {
      int var2 = (var0 ^ 25013) & 65535;
      if (d[var2] == null) {
         char[] var3 = c[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 77;
            case 1 -> 95;
            case 2 -> 170;
            case 3 -> 191;
            case 4 -> 8;
            case 5 -> 120;
            case 6 -> 205;
            case 7 -> 24;
            case 8 -> 240;
            case 9 -> 176;
            case 10 -> 25;
            case 11 -> 135;
            case 12 -> 237;
            case 13 -> 125;
            case 14 -> 80;
            case 15 -> 167;
            case 16 -> 208;
            case 17 -> 69;
            case 18 -> 68;
            case 19 -> 60;
            case 20 -> 207;
            case 21 -> 41;
            case 22 -> 169;
            case 23 -> 218;
            case 24 -> 35;
            case 25 -> 134;
            case 26 -> 89;
            case 27 -> 12;
            case 28 -> 138;
            case 29 -> 76;
            case 30 -> 216;
            case 31 -> 6;
            case 32 -> 105;
            case 33 -> 118;
            case 34 -> 177;
            case 35 -> 122;
            case 36 -> 46;
            case 37 -> 126;
            case 38 -> 109;
            case 39 -> 106;
            case 40 -> 196;
            case 41 -> 96;
            case 42 -> 53;
            case 43 -> 59;
            case 44 -> 239;
            case 45 -> 70;
            case 46 -> 108;
            case 47 -> 147;
            case 48 -> 43;
            case 49 -> 232;
            case 50 -> 137;
            case 51 -> 44;
            case 52 -> 11;
            case 53 -> 180;
            case 54 -> 224;
            case 55 -> 155;
            case 56 -> 2;
            case 57 -> 213;
            case 58 -> 113;
            case 59 -> 188;
            case 60 -> 31;
            case 61 -> 244;
            case 62 -> 171;
            case 63 -> 93;
            case 64 -> 144;
            case 65 -> 255;
            case 66 -> 7;
            case 67 -> 62;
            case 68 -> 173;
            case 69 -> 50;
            case 70 -> 34;
            case 71 -> 79;
            case 72 -> 4;
            case 73 -> 187;
            case 74 -> 111;
            case 75 -> 84;
            case 76 -> 124;
            case 77 -> 160;
            case 78 -> 14;
            case 79 -> 130;
            case 80 -> 117;
            case 81 -> 192;
            case 82 -> 82;
            case 83 -> 110;
            case 84 -> 131;
            case 85 -> 250;
            case 86 -> 40;
            case 87 -> 83;
            case 88 -> 186;
            case 89 -> 86;
            case 90 -> 165;
            case 91 -> 45;
            case 92 -> 22;
            case 93 -> 203;
            case 94 -> 94;
            case 95 -> 20;
            case 96 -> 56;
            case 97 -> 214;
            case 98 -> 101;
            case 99 -> 222;
            case 100 -> 172;
            case 101 -> 174;
            case 102 -> 65;
            case 103 -> 206;
            case 104 -> 136;
            case 105 -> 39;
            case 106 -> 152;
            case 107 -> 200;
            case 108 -> 236;
            case 109 -> 128;
            case 110 -> 54;
            case 111 -> 248;
            case 112 -> 85;
            case 113 -> 150;
            case 114 -> 91;
            case 115 -> 249;
            case 116 -> 168;
            case 117 -> 148;
            case 118 -> 115;
            case 119 -> 57;
            case 120 -> 162;
            case 121 -> 13;
            case 122 -> 97;
            case 123 -> 154;
            case 124 -> 226;
            case 125 -> 9;
            case 126 -> 179;
            case 127 -> 55;
            case 128 -> 119;
            case 129 -> 209;
            case 130 -> 211;
            case 131 -> 37;
            case 132 -> 161;
            case 133 -> 253;
            case 134 -> 102;
            case 135 -> 166;
            case 136 -> 252;
            case 137 -> 74;
            case 138 -> 17;
            case 139 -> 21;
            case 140 -> 229;
            case 141 -> 47;
            case 142 -> 223;
            case 143 -> 146;
            case 144 -> 100;
            case 145 -> 143;
            case 146 -> 247;
            case 147 -> 219;
            case 148 -> 78;
            case 149 -> 58;
            case 150 -> 151;
            case 151 -> 140;
            case 152 -> 73;
            case 153 -> 3;
            case 154 -> 107;
            case 155 -> 197;
            case 156 -> 193;
            case 157 -> 158;
            case 158 -> 212;
            case 159 -> 221;
            case 160 -> 195;
            case 161 -> 202;
            case 162 -> 28;
            case 163 -> 175;
            case 164 -> 27;
            case 165 -> 116;
            case 166 -> 87;
            case 167 -> 26;
            case 168 -> 225;
            case 169 -> 129;
            case 170 -> 99;
            case 171 -> 88;
            case 172 -> 42;
            case 173 -> 61;
            case 174 -> 104;
            case 175 -> 15;
            case 176 -> 141;
            case 177 -> 30;
            case 178 -> 189;
            case 179 -> 139;
            case 180 -> 33;
            case 181 -> 90;
            case 182 -> 29;
            case 183 -> 227;
            case 184 -> 246;
            case 185 -> 241;
            case 186 -> 98;
            case 187 -> 127;
            case 188 -> 123;
            case 189 -> 243;
            case 190 -> 194;
            case 191 -> 92;
            case 192 -> 32;
            case 193 -> 52;
            case 194 -> 16;
            case 195 -> 157;
            case 196 -> 63;
            case 197 -> 112;
            case 198 -> 233;
            case 199 -> 254;
            case 200 -> 0;
            case 201 -> 114;
            case 202 -> 159;
            case 203 -> 251;
            case 204 -> 49;
            case 205 -> 234;
            case 206 -> 1;
            case 207 -> 245;
            case 208 -> 235;
            case 209 -> 10;
            case 210 -> 149;
            case 211 -> 81;
            case 212 -> 231;
            case 213 -> 121;
            case 214 -> 242;
            case 215 -> 153;
            case 216 -> 19;
            case 217 -> 23;
            case 218 -> 184;
            case 219 -> 18;
            case 220 -> 164;
            case 221 -> 230;
            case 222 -> 64;
            case 223 -> 72;
            case 224 -> 163;
            case 225 -> 38;
            case 226 -> 238;
            case 227 -> 182;
            case 228 -> 210;
            case 229 -> 201;
            case 230 -> 220;
            case 231 -> 183;
            case 232 -> 185;
            case 233 -> 66;
            case 234 -> 178;
            case 235 -> 199;
            case 236 -> 36;
            case 237 -> 132;
            case 238 -> 103;
            case 239 -> 51;
            case 240 -> 215;
            case 241 -> 133;
            case 242 -> 156;
            case 243 -> 217;
            case 244 -> 142;
            case 245 -> 190;
            case 246 -> 204;
            case 247 -> 48;
            case 248 -> 181;
            case 249 -> 145;
            case 250 -> 67;
            case 251 -> 5;
            case 252 -> 71;
            case 253 -> 75;
            case 254 -> 228;
            default -> 198;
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

   public static Field s(long var0) {
      int var2 = q(var0);
      Object var3 = e[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = f[var2];
         int var5 = var4.indexOf(8);
         Class var6 = r(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = r(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = i(var10, var8, var9);
            if (var11 != null) {
               e[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = j(var12[var13], var8, var9);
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
               var10 = r(1047425241684125L);
            }
         }
      }
   }

   public static CommandSyntaxException a(CommandSyntaxException var0) {
      return var0;
   }

   public static Method t(long var0) {
      int var2 = q(var0);
      Object var3 = e[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = f[var2];
         int var5 = var4.indexOf(8);
         Class var6 = r(Long.parseLong(var4.substring(0, var5), 36));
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
            var13 = r(Long.parseLong(var4.substring(var10, var15), 36));
            if (var14 < var11) {
               var12[var14] = var13;
            }

            var10 = var15 + 1;
         }

         Class var21 = var6;

         while (true) {
            Method var24 = i(var21, var8, var13, var11, var12);
            if (var24 != null) {
               e[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = r(1047425241684125L);
               break;
            }
         }

         var21 = var6;

         while (true) {
            Class[] var25;
            if ((var25 = var21.getInterfaces()) != null) {
               for (int var16 = 0; var16 < var25.length; var16++) {
                  Method var17 = j(var25[var16], var8, var13, var11, var12);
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
               var21 = r(1047425241684125L);
            }
         }
      }
   }

   public static Method j(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = i(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = j(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   public static Field j(Class var0, String var1, Class var2) {
      Field var3 = i(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = j(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   public static int q(long var0) {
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
               case 0 -> 28;
               case 1 -> 22;
               case 2 -> 21;
               case 3 -> 16;
               case 4 -> 43;
               case 5 -> 48;
               case 6 -> 30;
               case 7 -> 4;
               case 8 -> 9;
               case 9 -> 54;
               case 10 -> 14;
               case 11 -> 32;
               case 12 -> 0;
               case 13 -> 24;
               case 14 -> 15;
               case 15 -> 55;
               case 16 -> 25;
               case 17 -> 45;
               case 18 -> 12;
               case 19 -> 37;
               case 20 -> 8;
               case 21 -> 52;
               case 22 -> 29;
               case 23 -> 56;
               case 24 -> 17;
               case 25 -> 50;
               case 26 -> 6;
               case 27 -> 57;
               case 28 -> 36;
               case 29 -> 41;
               case 30 -> 5;
               case 31 -> 35;
               case 32 -> 61;
               case 33 -> 49;
               case 34 -> 31;
               case 35 -> 23;
               case 36 -> 34;
               case 37 -> 47;
               case 38 -> 58;
               case 39 -> 7;
               case 40 -> 20;
               case 41 -> 63;
               case 42 -> 38;
               case 43 -> 19;
               case 44 -> 53;
               case 45 -> 44;
               case 46 -> 42;
               case 47 -> 13;
               case 48 -> 51;
               case 49 -> 26;
               case 50 -> 1;
               case 51 -> 33;
               case 52 -> 3;
               case 53 -> 46;
               case 54 -> 62;
               case 55 -> 10;
               case 56 -> 39;
               case 57 -> 2;
               case 58 -> 40;
               case 59 -> 18;
               case 60 -> 11;
               case 61 -> 59;
               case 62 -> 60;
               default -> 27;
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

   public static Class r(long var0) {
      Class var3 = null;
      int var2 = q(var0);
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

   public void exec(LiteralArgumentBuilder var1) {
      e<"ô">(
         var1,
         (Command)var0 -> {
            EntityDataObject var1x = new EntityDataObject(
               m$$NFwgcXkDIj9yuYZRjcpoOaS9GZzq2TFLp7bDcaGxm2JXu2svrlX19D1PKKUTrhoSlrEbKunz4fOj0bjlLaeJb5h3eD9d9Trge.field_1724
            );
            NbtPath var2 = e<"l">(b(25015, -27926), 1414599238598432L);
            MutableText var3 = e<"l">(1574638328313854L);
            var3 = e<"ô">(var3, b(25012, -16000), 2250782961284586L);

            try {
               List var4 = e<"ô">(var2, e<"ô">(var1x, 1668540847233597L), 1502865459000312L);

               try {
                  if (!e<"ô">(var4, 1804833551608314L)) {
                     e<"ô">(e<"ô">(var3, " ", 2250782961284586L), e<"l">((NbtElement)e<"ô">(var4, 2283459459064023L), 1883637099874572L), 2113647934578168L);
                  }
               } catch (CommandSyntaxException var5) {
                  throw a(var5);
               }
            } catch (CommandSyntaxException var6) {
               e<"ô">(var3, b(25014, 31178), 2250782961284586L);
            }

            e<"l">(var3, e<"l">(-1, 2026758103555038L), 1948516330442862L);
            return 1;
         },
         2045414085731624L
      );
   }

   public static String m$$UVYlG8vwDzZs5gNqX6ulE2VMHHnFTatX4EPDY7HMWlYrqSx4IZGhJKzDIdvR7sy4zgDfXoiDsX8TjVaCpyoccSbOYygdcXbiw(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-103, 92, 83, -30, 105, 50, -69, -74, -33, -31, 65};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 11];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
