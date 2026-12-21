package me.mioclient;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.InvalidIdentifierException;

public record m$$m94zvEqXzHSYregQvagpruxiQ9XgnDxwdKSR3zCAwXFCE08TOlxOp579rx7JSsp5JAGvPsuv45gtBjOHih7tifJUK9ehZ3NRz() {
   public final ItemStack m$$6pIQ6LelBP57U6OFEJ7qZ0j0EG5xJzod3tsnmsHAh8tAOMbozaPEDO1OjognoDcGQpT5NbRPAO6QJPSuhaUZfyfvffH25ugkn;
   public final ItemStack m$$FzGaVF04zf4bHAgLIQjiwUu2vh4Q5DLEp1aofOyDL4m6k1hZzpzY4yoXW7vMtA4Lw1wvTWSYR85MEIMILHtMY8OEWnrIKUJQh;
   public static int āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁;
   public static final Object[] a = new Object[41];
   public static final String[] b = new String[41];

   public m$$m94zvEqXzHSYregQvagpruxiQ9XgnDxwdKSR3zCAwXFCE08TOlxOp579rx7JSsp5JAGvPsuv45gtBjOHih7tifJUK9ehZ3NRz(ItemStack var1, ItemStack var2) {
      this.m$$6pIQ6LelBP57U6OFEJ7qZ0j0EG5xJzod3tsnmsHAh8tAOMbozaPEDO1OjognoDcGQpT5NbRPAO6QJPSuhaUZfyfvffH25ugkn = var1;
      this.m$$FzGaVF04zf4bHAgLIQjiwUu2vh4Q5DLEp1aofOyDL4m6k1hZzpzY4yoXW7vMtA4Lw1wvTWSYR85MEIMILHtMY8OEWnrIKUJQh = var2;
   }

   public static m$$m94zvEqXzHSYregQvagpruxiQ9XgnDxwdKSR3zCAwXFCE08TOlxOp579rx7JSsp5JAGvPsuv45gtBjOHih7tifJUK9ehZ3NRz m$$PDGdGO4cel3EgxdSiyQRYUtO2rjKzJMWTYO08WrbbOejXhJfxgYs2CgxiSm3t8FLc3SULtimqD4FCG3xI2XIW5lutCX38s0Lg(
      ItemStack var0, int var1
   ) {
      try {
         if (!a<"B">(a<"Q">(var0, 1651604281358663L), 2884666191443107L)) {
            return null;
         }
      } catch (InvalidIdentifierException var12) {
         throw a(var12);
      }

      ContainerComponent var2 = (ContainerComponent)a<"Q">(var0, DataComponentTypes.field_49622, 1737810079611063L);

      try {
         if (var2 == null) {
            return null;
         }
      } catch (InvalidIdentifierException var11) {
         throw a(var11);
      }

      HashMap var3 = new HashMap();
      List var4 = a<"Q">(a<"Q">(var2, 2089584348745274L), 2796243738433455L);
      Iterator var5 = a<"Q">(var4, 2547642167602395L);

      while (a<"Q">(var5, 1427830947823109L)) {
         ItemStack var6 = (ItemStack)a<"Q">(var5, 1913518359839494L);

         try {
            if (a<"Q">(var6, 2604615051313546L)) {
               continue;
            }
         } catch (InvalidIdentifierException var10) {
            throw a(var10);
         }

         Item var7 = a<"Q">(var6, 1651604281358663L);
         a<"Q">(
            var3,
            var7,
            a<"B">(1 + a<"Q">((Integer)a<"Q">(var3, var7, a<"B">(0, 1616648360680525L), 2234501395915378L), 1365140832428805L), 1616648360680525L),
            2683903056809401L
         );
      }

      try {
         if (a<"Q">(var3, 1815880554936274L)) {
            return null;
         }
      } catch (InvalidIdentifierException var9) {
         throw a(var9);
      }

      Entry var13 = (Entry)a<"Q">(
         a<"Q">(a<"Q">(a<"Q">(var3, 2468684919215255L), 1502162795332670L), a<"B">(2380069887064428L), 2434420175539457L), null, 2142170016594191L
      );

      try {
         if (var13 == null) {
            return null;
         }
      } catch (InvalidIdentifierException var8) {
         throw a(var8);
      }

      return new m$$m94zvEqXzHSYregQvagpruxiQ9XgnDxwdKSR3zCAwXFCE08TOlxOp579rx7JSsp5JAGvPsuv45gtBjOHih7tifJUK9ehZ3NRz(
         var0, a<"Q">((Item)a<"Q">(var13, 1858185340776929L), 1975228195262146L)
      );
   }

   public ItemStack m$$i8tz9CMjndZyinEnLrXq9AqFaZngn3s9PIZ6KSbJRWvwpe5CqvmWl5bevDt3jO1g8pw44K00ZoEA9p82MMI79K0ovw7kGAcwd(int var1) {
      return this.m$$6pIQ6LelBP57U6OFEJ7qZ0j0EG5xJzod3tsnmsHAh8tAOMbozaPEDO1OjognoDcGQpT5NbRPAO6QJPSuhaUZfyfvffH25ugkn;
   }

   public ItemStack m$$LUzwaJxPgnEVDqdOinfhXUbNQeBQJvadQfIYuMtsL99DFmdoPdochYo1XD08htIzDU3gLt5C8mFKa4z0q6kD5X6wLKemUYFj7(int var1) {
      return this.m$$FzGaVF04zf4bHAgLIQjiwUu2vh4Q5DLEp1aofOyDL4m6k1hZzpzY4yoXW7vMtA4Lw1wvTWSYR85MEIMILHtMY8OEWnrIKUJQh;
   }

   static {
      a();
      long var6 = 7481471916760334400L;
      long var10002 = 8336120668647570942L ^ var6;
      byte var10001 = -1;
      long var4 = var10002;
      āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = (int)var4;
      long var2 = 6886254739901351574L;
      var10002 = 1526010481686204505L ^ var2;
      var10001 = -1;
      long var0 = var10002;
      āȁ́Ё؁܁ࠁँਁଁก༁ခᄁሁጁᐁᔁᘁᜁ᠁ᤁᨁᬁᰁᴁḁἁ℁∁⌁␁━✁⠁⤁⨁⬁Ⰱⴁ⸁⼁、㄁㈁㌁㐁㔁㘁㜁㠁㤁㨁㬁㰁㴁㸁㼁䀁䄁䈁䌁䐁䔁䘁䜁䠁䤁䨁䬁䰁䴁丁企倁儁刁匁吁唁嘁圁堁夁威嬁封崁币弁态愁戁持搁攁昁朁栁椁樁欁氁洁渁漁瀁焁爁猁琁甁瘁省码礁稁笁簁紁縁缁老脁舁茁萁蔁蘁蜁蠁褁訁謁谁贁踁輁送鄁鈁錁鐁锁阁霁頁餁騁鬁鰁鴁鸁鼁ꀁꄁꈁꌁꐁꔁꘁ꜁ꠁ꤁ꨁꬁ각괁긁꼁뀁넁눁댁됁딁똁뜁렁뤁먁묁밁봁 = a<"B">(
         var0, 2275369940276527L
      );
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
               case 0 -> 0;
               case 1 -> 51;
               case 2 -> 23;
               case 3 -> 14;
               case 4 -> 10;
               case 5 -> 62;
               case 6 -> 33;
               case 7 -> 35;
               case 8 -> 55;
               case 9 -> 52;
               case 10 -> 47;
               case 11 -> 15;
               case 12 -> 18;
               case 13 -> 36;
               case 14 -> 9;
               case 15 -> 28;
               case 16 -> 31;
               case 17 -> 61;
               case 18 -> 16;
               case 19 -> 26;
               case 20 -> 1;
               case 21 -> 46;
               case 22 -> 49;
               case 23 -> 59;
               case 24 -> 29;
               case 25 -> 24;
               case 26 -> 41;
               case 27 -> 4;
               case 28 -> 37;
               case 29 -> 11;
               case 30 -> 56;
               case 31 -> 54;
               case 32 -> 3;
               case 33 -> 60;
               case 34 -> 17;
               case 35 -> 7;
               case 36 -> 50;
               case 37 -> 34;
               case 38 -> 13;
               case 39 -> 39;
               case 40 -> 48;
               case 41 -> 27;
               case 42 -> 6;
               case 43 -> 5;
               case 44 -> 43;
               case 45 -> 53;
               case 46 -> 45;
               case 47 -> 32;
               case 48 -> 30;
               case 49 -> 19;
               case 50 -> 38;
               case 51 -> 44;
               case 52 -> 57;
               case 53 -> 8;
               case 54 -> 21;
               case 55 -> 2;
               case 56 -> 40;
               case 57 -> 20;
               case 58 -> 42;
               case 59 -> 63;
               case 60 -> 25;
               case 61 -> 58;
               case 62 -> 12;
               default -> 22;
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
      a[0] = "2 \u0007\u001b\u0007\u00069/\u0016T`\u0004,$\u0016\u001f[";
      a[1] = int.class;
      b[1] = "java/lang/Integer";
      a[2] = "H\u001c\u0012C\u0010+V\u0014\b\fw*G\u000f\u0005VQ,";
      a[3] = boolean.class;
      b[3] = "java/lang/Boolean";
      a[4] = "^R=\\5)@Z'\u0013H9@";
      a[5] = "\u000f9:n\u0015k\u00111 !Hj\u0017=-b\u0015M\u0011*)nV";
      a[6] = "ZPs\u0003$XZPd_(W@\u001bdA(BGj6\u001ap\b";
      a[7] = "s\t@m\u001f\bs\tW1\u0013\u0007iBW/\u0013\u0012n3\u0005tKS";
      a[8] = "\u001e<jcU[\u001e<}?YT\u0004w}!YA\u0003\u0006'~\u000b\u0003";
      a[9] = ",\u0016\u0010ecy'\u0019\u0001*\u0002w,\u0012\u0005p";
      a[10] = "-\u0014d\u00186X3\u001c~WUL7";
      a[11] = "\u00102\u001e/J\u0001\u000e:\u0004`)\u0015\nw- \u0010\u0006\u0003";
      a[12] = "6^2I\u001f06^%\u0015\u0013?,\u0015%\u000b\u0013*+d\u007fUJa";
      a[13] = "wL 6aZiD:y\u0000_iD99.C";
      a[14] = "}p*%&icx0jKsza=6ihxc";
      a[15] = "'ZP3\u0006\b9RJ|d\u0014>O";
      a[16] = "/=zi,K!4=a+Pl5p \bB\u0010\f\u001bl\u0007\\8:=5\u0006c\u000b=>s\u000eWr:$`\u0003T(a\u0010F\u000bK-\"-k*\u0017\u000bhgE3A\u0005\t>1\r\u0010:\r\fA\u0010\u001d#\u001c11\fk8k<G\u0007lr\";L)\u0015\u0005\u001c\u0010]\u0007m\u0004\u0017fU2W\u000f0%W\u0007ct(bE\u0004";
      a[17] = "&6#\u000329(?d\u000b5\"e>)J:\u0007\u001e!c&<\u0007\u007f\u00038\u0003\u000e8#;T\t,$\u000e!H4\u0012 \u0003jI\"2\u0001{\u0001\u007f;2e=\u0018;\u0014=\u0000x\u0019]\\\u00193\u007f\u0000=4\u0013\u0010$\u0004>+0\u001a\u001e\u001ai\t\u001a\u0017\u0019&}X\f>\"\u001d|\u001d\t\u0019*ao\u001a6\u0002.ku\u001fo'#g|&6";
      a[18] = long.class;
      b[18] = "java/lang/Long";
      a[19] = "sd7\u0013EEze8}X\u001ei\u0002?\u0019D\u0015\u0015$)L\u0005Cl#5\u001c9";
      a[20] = "xQ7J\u0000\u0016&S`Pz\u0013(Q\u0017Y\n\u000fA\u0010)Q\u0010\u0013!Rl\u0005\u0018s";
      a[21] = "+\u001d\"ioaqAb$RclXuq7\u0018+]q%5qkZvqR";
      a[22] = "D\u0004s\tl\u0018M\u0005|gnLFA\u007f ~%ZC#[+\\]_sgv\u001dCRnZ\u007f\u001cL<";
      a[23] = "v\u0014_\b\u0019<%\u001bY\u0012x('\u000bY\u0012\u0014\u001auF\u0001Dxp{GTIB08\u0007Iu";
      a[24] = "5\u0003\u001a+\u000bQf\f\u001c1jEd\u001c\u001c1\u0006w4PBgV 7ZMk\u001a[uQB.j\u001ey\rG$\nQq\u000b\u0016V";
      a[25] = "z\u001fGv-Iu\u0012\u001b|BD? \u001bd>TDW\u0006y(E$\u0015C- %";
      a[26] = "\u0004okr=%P#.m^3Vn\u0017\u007f/\\\u0005b9),<Jj?x^";
      a[27] = "o\\j2(71^=(R4;WpLl\";\u001c~,#*=M\f";
      a[28] = "n\u001e<a^=.]||bb>Slk\u000ePl\u001f10b;0Iqm\u0013h?Ok\f";
      a[29] = "2\u0014\u0012)/R{\u0011T4\u0010[o\u0004J<|i?G\u0016k!>9\u0007CfwWy\u0000D2\u0010";
      a[30] = "[g\u001b\u0013?\u0003\t~\u0005\nC\u0007\u0010C\u001c\u0016.`T~\u0015V1\u0000\u001bv\u0013\u0007C^\u001acC\u001f#\u0011\u0012e\u0012m";
      a[31] = "YW'UL=VZ{_#>\nYYEo<\tLc[_QYUs\u0004Q1\u0016]uU#o\u0017H%MC \u001fNt?\u001d!\n\u001el_R)\fO\u001e";
      a[32] = "\f\\>0Z\u0010_Pp?d'VF2 \\\u000b%VCl.H Pp-\u0002D\u0004\\H\u001f\"\u0010\u001dyBk\u001e>\u001eKg\u0015\u0003''\u000fgh\u0007F\rj9kY=\u001cX~\u0011 \u0015X\\o3=+\u0007W]\u0013U\u001e&\\Em\u0016\u0000W\\I*6:![H252;e;6\u0000>5JN#\u001eA\u0005\fPQ\u000f\u001d\u0000[r<T\u0012\u0019[\u0002)\u001bH[\f{.\u0007\u0018g";
      a[33] = "=}!\u007f\f\u0010i1d`o\u0002eefv\u0015\bdoTn1\u0000f}s\u001f\u0006\u0003|kqx\u001d\u0014;=\u001e";
      a[34] = "\u0014)2 \u0010\u0007T.5tw\u000bF&[t\u001d\u0010D9<o\nW\u0012Vjt\u0014\u0010S58m\n\t/";
      a[35] = "#~[\u007fq`,s\u0007u\u001ea{p\u0018dEaa\fY*$} u\u0003vd0\u001d";
      a[36] = "uo-)~5gq<\u007fC$`a7{?\"f\fti%;fi*kr!\u001c";
      a[37] = "Io\u0016p\r\u0012\u001a`\u0010jl\u0006\u0018p\u0010j\u00004J=N5lY\ri\u001am\f\u001bH=\u0012\r";
      a[38] = "8'@MmL7*\u001cG\u0002X{)y\u0019rM='\u0019VzKlUGWo\u001bt5\b_iJ\u0006k\tJ9Rf$\u0001Lh ";
      a[39] = "\u0015\u0003w\u0004\u001f\u0011U\u0004pPx\u0004I8\u007fB\u0004xG\u001f~\u0002E\bU\u0001oTx";
      a[40] = "4>\u0014\u0007ta'x\u000f\u0007Ejrj.V\u001bc192V:_\u001d\u001eR\u0002#L\f\u007f*\u000b\u0017R\u00004X9:me\u0002\u0005\r\u001bs=\u001d\u0005\u0006?h\u0018\rW]\u0015ib\u00037W7A\u0003\";\t.R>\u001d7\u0003\u000fJ.\u00161W\nb!-T5&>\u0013\r\b\u0006$J5\u00194\u001a\u001ao%\"3V*\u007f\u0018\u00181gx>n+U]8}.6i]=j4&\t\u001fx><F";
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

   public static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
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
               var10 = b(703562142089675L);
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
               var21 = b(703562142089675L);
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
               var21 = b(703562142089675L);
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
         if (var6 != 164 && var6 != 192 && var6 != 'E' && var6 != 'f') {
            var9 = d(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'Q') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'B') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = c(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 164) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 192) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'E') {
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
            "me/mioclient/m$$m94zvEqXzHSYregQvagpruxiQ9XgnDxwdKSR3zCAwXFCE08TOlxOp579rx7JSsp5JAGvPsuv45gtBjOHih7tifJUK9ehZ3NRz"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }
}
