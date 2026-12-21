package me.mioclient;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import me.mioclient.m..cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY;
import net.minecraft.util.InvalidIdentifierException;

enum m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$2 {
   public static final long a;
   public static final Object[] d = new Object[17];
   public static final String[] e = new String[17];

   public m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$2(
      String var3
   ) {
   }

   static {
      b();
      long var0 = 8850794104650031162L;
      long var10002 = 3855672770389603016L ^ var0;
      byte var10001 = -1;
      a = var10002;
   }

   public static int e(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (e[var2] != null) {
         return var2;
      } else {
         Object var3 = d[var2];
         if (!(var3 instanceof String)) {
            return var2;
         } else {
            byte var4 = 0;

            var4 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 11;
               case 1 -> 9;
               case 2 -> 10;
               case 3 -> 50;
               case 4 -> 55;
               case 5 -> 8;
               case 6 -> 45;
               case 7 -> 39;
               case 8 -> 1;
               case 9 -> 35;
               case 10 -> 30;
               case 11 -> 13;
               case 12 -> 18;
               case 13 -> 34;
               case 14 -> 24;
               case 15 -> 52;
               case 16 -> 17;
               case 17 -> 20;
               case 18 -> 61;
               case 19 -> 40;
               case 20 -> 3;
               case 21 -> 60;
               case 22 -> 33;
               case 23 -> 51;
               case 24 -> 28;
               case 25 -> 36;
               case 26 -> 41;
               case 27 -> 25;
               case 28 -> 6;
               case 29 -> 12;
               case 30 -> 58;
               case 31 -> 2;
               case 32 -> 47;
               case 33 -> 42;
               case 34 -> 19;
               case 35 -> 54;
               case 36 -> 46;
               case 37 -> 23;
               case 38 -> 49;
               case 39 -> 32;
               case 40 -> 15;
               case 41 -> 38;
               case 42 -> 21;
               case 43 -> 16;
               case 44 -> 59;
               case 45 -> 31;
               case 46 -> 48;
               case 47 -> 5;
               case 48 -> 7;
               case 49 -> 4;
               case 50 -> 0;
               case 51 -> 62;
               case 52 -> 29;
               case 53 -> 14;
               case 54 -> 56;
               case 55 -> 22;
               case 56 -> 57;
               case 57 -> 26;
               case 58 -> 63;
               case 59 -> 37;
               case 60 -> 43;
               case 61 -> 53;
               case 62 -> 44;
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

            e[var2] = new String(var10);
            return var2;
         }
      }
   }

   public static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 186 && var6 != 'q' && var6 != 233 && var6 != 207) {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 226) {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 'M') {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 186) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 'q') {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 233) {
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

   public static void b() {
      d[0] = "$\u001c\t\u0012}\u000b*\u0015N\u001az\u0010g\u0014\u0003[L\u001e;!e\u000e_587\u00155zT\u000e7a\u001cz\r\u0001\u0018HGdT:\u001bu\u0013w3:,\u0016\u000f %\u001f)m=Y.>(@\u000fs-\u001b0i\u0010\u007f\u0016>+I:D';:\u0015\u000bb\b\u0000.I,G.~4nFDQ|+\u001f\rC\u0016\u00013E\u0016#\r#\u0017V,n";
      d[1] = int.class;
      e[1] = "java/lang/Integer";
      d[2] = void.class;
      e[2] = "java/lang/Void";
      d[3] = double.class;
      e[3] = "java/lang/Double";
      d[4] = "\u000b`7\u001ew=\u0015h-Q:'\u000fb4\r+-\u000fuo+0%\u0004T/\u0016-";
      d[5] = boolean.class;
      e[5] = "java/lang/Boolean";
      d[6] = "R.!!:;\\'f)= \u0011&+h)9K~K\n\n\u0003M};\t2#T\u001cju8e^)~;9\u001eW\u0013b\u0003:\u001am\re6\u001b\u0007\u000b$v%%\u0015t:\\\u000e\u0001lf\t]\u001a`c\u0007>v*0<f\u007f85`\u000eL\u00196\u001a\u0016aL\u001cC\u0002g&v'N\u0015\u001eb~\f}#\u0012ck\u001a>\u0018c";
      d[7] = "\rp\u0017j[8\u0003yPb\\#Nx\u001d#h8\u0015|lAY/QmAaB\u0015#clPzc/qae\u0001&\u001a$\u000fhU34X}c_dT\u007fkc~\u0018\bg[Sa/:OMbS\u00130`\bOJaVOlrH2$drEu-\u0002Ai\u007f{e.TZu_-V\\tAc 1aX@\u007f";
      d[8] = float.class;
      e[8] = "java/lang/Float";
      d[9] = ")M\u000b\u000f};\"B\u001a@\u0015;,M\t";
      d[10] = "\u0010x1@Cv\u001eqvHDmSp;\tG~\u0017*sbms\u001fsOFM\\0|}lOu5iNeBu3NT@\u001ek?*z]zv\u001awYKGq\u001eYL\\\u001f]\u0012u){y EYq~\u0012s\nIj\u001aL(D,[Bc-\b+mIBj\u000eenU~\u007f\b_Q\\r`4~vk\u001f";
      d[11] = "k\nA1\u0019b`\u0005P~xlk\u000eT$";
      d[12] = "r\u0018yE)zo\u0000-|hzk\tk|+}a\n|\u001foj/T\u0017Erx!\\*\u001dwl{d";
      d[13] = ">X\u0010\u0018,\u0000fXSL\u0011_dC\u0000ZOXdY\u0004&,T9F\u0015Ot\f{Ei";
      d[14] = "\u0005j\u0012=0e\\3\n~@vW.6h$dWRX;:%Q#\nc/e:";
      d[15] = "\u0016\u001dWU\\C\u000b\u0005\u0003l\u0002\u0002X\u0013D\u001d\bc$Zc\u001d(RO?]\u00158\u0015D\u0007Y\t\u0018\u001e(*F\u0005\u001e\u0017>\fX+\u0016j=Z[R7g\u001e\u001fi-\u0000C?Z\u007fV7\u001e\u000b<\t\b\u000b@%\u001a\u0001\u000eYL\u000b\u000e\u00030\u0005T\u001dZ}<\n\u0011\u000b<k(*c\u001d\u0013@\u0017YH?Yi\\8\u001f:Q9VZM\u0004\u001dV\u001eVALa\u0002\u0002\t\u0012\u001b\u001b^\n\r\u0016tZH\u0003\u0016\u0010\u000bZY\n\t.";
      d[16] = "T^\u001a\u0014V+\u0017XX\u000b4>D\u0012\u0011\u0011E4%nX6E\u0014\u0014\u0005=\bM\u0004S\u000e\u0005\fQ$Xb(\u0013]\"Qt\u000e\rs*,wX\u000e\n\u000b!T\u001d<u<\u0005uX*\u000e\u000bXA>\\P7\u0006o\u0018TVe\nA\fVh9\u0012WX(d6WA>>p\u0016%W\u0011\u0015Oe\u000eu[<\u0004\u0004YpSl\t9\bG\u001b\u0016X\"\fCcQQb\nB\n\t\t \t>Z\f[jP\u0003\u0002\tO0h";
   }

   public static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 1;
      long var6 = (Long)var4[var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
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
            "me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$2"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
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
      Object var3 = d[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = e[var2];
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
               d[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = f(820247196334925L);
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
                     d[var2] = var17;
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
               var21 = f(820247196334925L);
            }
         }
      }
   }

   public static Class f(long var0) {
      Class var3 = null;
      int var2 = e(var0);
      Object var4 = d[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(e[var2]);
            d[var2] = var3;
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

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
   }

   public static Field g(long var0) {
      int var2 = e(var0);
      Object var3 = d[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = e[var2];
         int var5 = var4.indexOf(8);
         Class var6 = f(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = f(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = c(var10, var8, var9);
            if (var11 != null) {
               d[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = d(var12[var13], var8, var9);
                  if (var11 != null) {
                     d[var2] = var11;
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
               var10 = f(820247196334925L);
            }
         }
      }
   }

   public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(
      cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY param1
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: getfield me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY.m$$RoZYiKp74OZfWDxyf8gC3psJCgCp3HbYSeU6Gp0sWENXenDRXtO7esJFNmvKdAaUGyCHYNlwcg7r3nxClApyn8avwZ2yxyJjl Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // 04: aload 1
      // 05: getfield me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY.m$$X7zVHzrUpQ81O4ibOUXiAKzNA9o7jm9WoKw47m3pgFdY7CKiMgRxoHua2hu2OEqdBtwMiTUPdOw6XEt6KViIgt3eDXCUFZOMO Z
      // 08: ifeq 21
      // 0b: aload 1
      // 0c: getfield me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY.m$$OxN7TztIbXdTMAtqhKNuVNlpJr98NDWKRguaXiwIrEObUcLG52hKg2eitycoJa45hVNDTXhYjvGIxgXKSOIzCTEAwCt1JSoxj Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 0f: ldc2_w 1041689882984908
      // 12: invokedynamic â (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17: checkcast java/lang/Float
      // 1a: goto 30
      // 1d: invokestatic me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$2.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 20: athrow
      // 21: aload 1
      // 22: getfield me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY.m$$Q27qECFp0uu03isHFDYYaiCG6LTSciv4df97qsKQiqwOTFJ6It50cKz72Nn8txGjKIx7C0S2Hwj3JIJXfmcTQrSv8i1cluAfu Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 25: ldc2_w 1041689882984908
      // 28: invokedynamic â (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: checkcast java/lang/Float
      // 30: ldc2_w 929659650154721
      // 33: invokedynamic â (Ljava/lang/Object;J)F bsm=me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: f2d
      // 39: getstatic java/util/concurrent/TimeUnit.SECONDS Ljava/util/concurrent/TimeUnit;
      // 3c: ldc2_w 1122293369521473
      // 3f: invokedynamic â (Ljava/lang/Object;DLjava/lang/Object;J)Z bsm=me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: istore 2
      // 45: aload 1
      // 46: aload 1
      // 47: getfield me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY.m$$X7zVHzrUpQ81O4ibOUXiAKzNA9o7jm9WoKw47m3pgFdY7CKiMgRxoHua2hu2OEqdBtwMiTUPdOw6XEt6KViIgt3eDXCUFZOMO Z
      // 4a: ifeq 63
      // 4d: aload 1
      // 4e: getfield me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY.m$$QQqIjG4I6oyApVnVR6JynYW0AGNQQFo7SGtHahuBVS3dZsvQZs2Hs6JSFLJiWWV9mMCUFpDfXuU1r4Ryo0wSTHgtLefy51O2b Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 51: ldc2_w 1041689882984908
      // 54: invokedynamic â (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: checkcast java/lang/Float
      // 5c: goto 72
      // 5f: invokestatic me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$2.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 62: athrow
      // 63: aload 1
      // 64: getfield me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY.m$$cLgUF63SK0Z2IZUwxdabntv3d56QH7kYNzE4u8Y8r5HuDwsKc2k2cz6FTM6vftRilWvFanhDENbV7PhI9fx7uGr7ciWD87SMj Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 67: ldc2_w 1041689882984908
      // 6a: invokedynamic â (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: checkcast java/lang/Float
      // 72: ldc2_w 929659650154721
      // 75: invokedynamic â (Ljava/lang/Object;J)F bsm=me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: putfield me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY.m$$BY2bbmx8sVCpmnKCa2m7nXGv6PMqlcSt1hZyhoUsDL2VRBIFbKiRlbP0H9C4bV5EFGMXYNhCULd5e0EgdtTGwrBhE3QsiS2Ol F
      // 7d: aload 1
      // 7e: getfield me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY.m$$Hs1i7xOVA1UxrCHI57T2rmLHsDDAsPsqZZtW0J54doS4RUTWKMzf5wojj4J1uGxx8dzp6mxjmDVxHyCBqvQHim0CfNCDT5XLr Lme/mioclient/m$$zmt5DFYWr64EawkWe9k1abqwjJhXmOiNRFjzHS4oyivAKqSBR8YBRV378uyfchY47y3ZsR9VE5sWLN4rIlAYM6AGroA7TQ1T0;
      // 81: aload 1
      // 82: aload 1
      // 83: getfield me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY.m$$X7zVHzrUpQ81O4ibOUXiAKzNA9o7jm9WoKw47m3pgFdY7CKiMgRxoHua2hu2OEqdBtwMiTUPdOw6XEt6KViIgt3eDXCUFZOMO Z
      // 86: ifeq 9f
      // 89: aload 1
      // 8a: getfield me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY.m$$cLgUF63SK0Z2IZUwxdabntv3d56QH7kYNzE4u8Y8r5HuDwsKc2k2cz6FTM6vftRilWvFanhDENbV7PhI9fx7uGr7ciWD87SMj Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // 8d: ldc2_w 1041689882984908
      // 90: invokedynamic â (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: checkcast java/lang/Float
      // 98: goto ae
      // 9b: invokestatic me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$2.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 9e: athrow
      // 9f: aload 1
      // a0: getfield me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY.m$$QQqIjG4I6oyApVnVR6JynYW0AGNQQFo7SGtHahuBVS3dZsvQZs2Hs6JSFLJiWWV9mMCUFpDfXuU1r4Ryo0wSTHgtLefy51O2b Lme/mioclient/m$$mgj7lOGjbnPkgEMabAelHtQHhlNSKm4rB7epPogjFfmhcDSq5Doh6VS98DnS8jwTu7f191DoI4u6rdhssxqxTfuBNqXyIciF5;
      // a3: ldc2_w 1041689882984908
      // a6: invokedynamic â (Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: checkcast java/lang/Float
      // ae: ldc2_w 929659650154721
      // b1: invokedynamic â (Ljava/lang/Object;J)F bsm=me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6: ldc2_w 1156951753028090
      // b9: invokedynamic â (Ljava/lang/Object;Ljava/lang/Object;FJ)V bsm=me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: iload 2
      // bf: ifeq ed
      // c2: aload 1
      // c3: aload 1
      // c4: getfield me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY.m$$X7zVHzrUpQ81O4ibOUXiAKzNA9o7jm9WoKw47m3pgFdY7CKiMgRxoHua2hu2OEqdBtwMiTUPdOw6XEt6KViIgt3eDXCUFZOMO Z
      // c7: ifne d9
      // ca: goto d1
      // cd: invokestatic me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$2.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // d0: athrow
      // d1: bipush 1
      // d2: goto da
      // d5: invokestatic me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$2.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // d8: athrow
      // d9: bipush 0
      // da: putfield me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY.m$$X7zVHzrUpQ81O4ibOUXiAKzNA9o7jm9WoKw47m3pgFdY7CKiMgRxoHua2hu2OEqdBtwMiTUPdOw6XEt6KViIgt3eDXCUFZOMO Z
      // dd: aload 1
      // de: getfield me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY.m$$RoZYiKp74OZfWDxyf8gC3psJCgCp3HbYSeU6Gp0sWENXenDRXtO7esJFNmvKdAaUGyCHYNlwcg7r3nxClApyn8avwZ2yxyJjl Lme/mioclient/m$$XzrXBqKQqN2Jn0GNFcniHao8p0sbRlcWsU1p4AVPJBMJwQgpgIRINokrwRnEPCrC2tvlIWnSSJ7MI9P55R8rWrHJbi7ijnqSz;
      // e1: getstatic me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$2.a J
      // e4: l2i
      // e5: ldc2_w 880497624173984
      // e8: invokedynamic â (Ljava/lang/Object;IJ)V bsm=me/mioclient/m$$cLoz4UwY1GSOQzXYErRtEVYBhrEoLPlj4BbRpZV1TLY7qk3wQNZabEq1LQPwG2CSYkgd7XrSLVNpuykeq21bMvSkKk4Fe5RrY$m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ed: return
   }
}
