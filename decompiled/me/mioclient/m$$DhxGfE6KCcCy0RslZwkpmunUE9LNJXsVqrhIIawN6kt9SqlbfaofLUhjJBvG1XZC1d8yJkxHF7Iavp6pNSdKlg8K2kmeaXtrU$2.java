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
import java.util.List;
import me.mioclient.m..c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr;
import net.minecraft.util.InvalidIdentifierException;

enum m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2 {
   public static final String[] a;
   public static final String[] b;
   public static final Object[] e = new Object[30];
   public static final String[] f = new String[30];

   public m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2(String var3) {
   }

   public List m$$tYPCqVTEwMHSL5qKxLiYhldokGzlMNeiNGBEB1zIT52A6PRFVcAOnt31hzq5jJFpcXnfmstTgVcRfzXy3WjSOcGi4CsN2w8sJ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: new java/io/File
      // 003: dup
      // 004: getstatic java/io/File.separator Ljava/lang/String;
      // 007: getstatic java/io/File.separator Ljava/lang/String;
      // 00a: sipush -25613
      // 00d: sipush 324
      // 010: invokestatic me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.a (II)Ljava/lang/String;
      // 013: dup_x2
      // 014: pop
      // 015: sipush -25609
      // 018: sipush -13404
      // 01b: invokestatic me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.a (II)Ljava/lang/String;
      // 01e: swap
      // 01f: sipush -25615
      // 022: sipush 8252
      // 025: invokestatic me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.a (II)Ljava/lang/String;
      // 028: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001\u0001" ]
      // 02d: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 030: astore 1
      // 031: aload 1
      // 032: ldc2_w 1650056195094063
      // 035: invokedynamic H (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: ifeq 050
      // 03d: aload 1
      // 03e: ldc2_w 1825329584960530
      // 041: invokedynamic H (Ljava/lang/Object;J)Z bsm=me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: ifne 05c
      // 049: goto 050
      // 04c: invokestatic me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 04f: athrow
      // 050: new java/io/FileNotFoundException
      // 053: dup
      // 054: invokespecial java/io/FileNotFoundException.<init> ()V
      // 057: athrow
      // 058: invokestatic me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 05b: athrow
      // 05c: new java/io/FileInputStream
      // 05f: dup
      // 060: aload 1
      // 061: invokespecial java/io/FileInputStream.<init> (Ljava/io/File;)V
      // 064: astore 2
      // 065: aload 2
      // 066: ldc2_w 1584787045128769
      // 069: invokedynamic H (Ljava/lang/Object;J)[B bsm=me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: astore 3
      // 06f: aload 2
      // 070: ldc2_w 1085364214721009
      // 073: invokedynamic H (Ljava/lang/Object;J)V bsm=me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: aload 3
      // 079: arraylength
      // 07a: ifne 08a
      // 07d: ldc2_w 1404395187182978
      // 080: invokedynamic ÿ (J)Ljava/util/List; bsm=me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: areturn
      // 086: invokestatic me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 089: athrow
      // 08a: new java/util/ArrayList
      // 08d: dup
      // 08e: invokespecial java/util/ArrayList.<init> ()V
      // 091: astore 4
      // 093: getstatic me/mioclient/m$$RuwmWHVRItvxmMaDM8igR6sDB2JFqHNCoY5y1NrSiPSSXCNFq1zOr96XLrzw3eMOmD03qhHi90zZikPltVAfaBEzPrjsNnK82.m$$VqDc0eTAgzOPC4IU6WwZsiqEa0qk7QNmclpi6XPMtzLLBOqLUU9iWXMcrWVjw6jLdGlqrsVBwx7XuPXLTWk6HGDHuk8aGSTUx Lcom/google/gson/Gson;
      // 096: new java/lang/String
      // 099: dup
      // 09a: aload 3
      // 09b: getstatic java/nio/charset/StandardCharsets.UTF_8 Ljava/nio/charset/Charset;
      // 09e: invokespecial java/lang/String.<init> ([BLjava/nio/charset/Charset;)V
      // 0a1: ldc com/google/gson/JsonArray
      // 0a3: ldc2_w 1914034107147796
      // 0a6: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;J)Ljava/lang/Object; bsm=me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: checkcast com/google/gson/JsonArray
      // 0ae: astore 5
      // 0b0: bipush 0
      // 0b1: istore 6
      // 0b3: iload 6
      // 0b5: aload 5
      // 0b7: ldc2_w 1730721355274755
      // 0ba: invokedynamic H (Ljava/lang/Object;J)I bsm=me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: if_icmpge 18b
      // 0c2: aload 5
      // 0c4: iload 6
      // 0c6: ldc2_w 1427136052231308
      // 0c9: invokedynamic H (Ljava/lang/Object;IJ)Lcom/google/gson/JsonElement; bsm=me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: ldc2_w 1187150685114558
      // 0d1: invokedynamic H (Ljava/lang/Object;J)Lcom/google/gson/JsonObject; bsm=me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: astore 7
      // 0d8: aload 7
      // 0da: sipush -25616
      // 0dd: sipush 9259
      // 0e0: invokestatic me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.a (II)Ljava/lang/String;
      // 0e3: ldc2_w 1858593704582266
      // 0e6: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: ifeq 185
      // 0ee: aload 7
      // 0f0: sipush -25614
      // 0f3: sipush 27120
      // 0f6: invokestatic me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.a (II)Ljava/lang/String;
      // 0f9: ldc2_w 1858593704582266
      // 0fc: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: ifeq 185
      // 104: goto 10b
      // 107: invokestatic me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 10a: athrow
      // 10b: aload 7
      // 10d: sipush -25611
      // 110: sipush -12782
      // 113: invokestatic me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.a (II)Ljava/lang/String;
      // 116: ldc2_w 1492881360138422
      // 119: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;J)Lcom/google/gson/JsonElement; bsm=me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: ldc2_w 1294475673418370
      // 121: invokedynamic H (Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: astore 8
      // 128: aload 7
      // 12a: sipush -25612
      // 12d: sipush -9131
      // 130: invokestatic me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.a (II)Ljava/lang/String;
      // 133: ldc2_w 1492881360138422
      // 136: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;J)Lcom/google/gson/JsonElement; bsm=me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: ldc2_w 1294475673418370
      // 13e: invokedynamic H (Ljava/lang/Object;J)Ljava/lang/String; bsm=me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: astore 9
      // 145: sipush -25610
      // 148: sipush 10061
      // 14b: invokestatic me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.a (II)Ljava/lang/String;
      // 14e: aload 9
      // 150: ldc2_w 2015206919290353
      // 153: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: ifeq 185
      // 15b: aload 4
      // 15d: aload 8
      // 15f: ldc2_w 1245050851191920
      // 162: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: ifne 185
      // 16a: goto 171
      // 16d: invokestatic me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 170: athrow
      // 171: aload 4
      // 173: aload 8
      // 175: ldc2_w 2073355627658588
      // 178: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;J)Z bsm=me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: pop
      // 17e: goto 185
      // 181: invokestatic me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2.a (Lnet/minecraft/util/InvalidIdentifierException;)Lnet/minecraft/util/InvalidIdentifierException;
      // 184: athrow
      // 185: iinc 6 1
      // 188: goto 0b3
      // 18b: aload 4
      // 18d: areturn
   }

   public static InvalidIdentifierException a(InvalidIdentifierException var0) {
      return var0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      b();
      String[] var5 = new String[8];
      int var3 = 0;
      String var2;
      int var4 = (var2 = (String).m$$2kDaFOsFxeW06Jh79hJBIqCUYviaCKnxYaL0g5P2UOjGN1RCRN6o2HABdOCr8Jx0zmaFiu0yNeE4CXDHOPqNRT0iCubRZx5rr<"IXSd6Sdaam1UcgScWDny",1764495322>())
         .length();
      char var1 = 6;
      int var8 = -1;

      label52:
      while (true) {
         byte var10000 = 69;
         String var10001 = var2.substring(++var8, var8 + var1);
         byte var10002 = -1;

         while (true) {
            label47: {
               char[] var24 = var10001.toCharArray();
               int var10004 = var24.length;
               int var6 = 0;
               byte var27 = var10000;
               var20 = var24;
               int var14 = var10004;
               byte var32;
               char[] var36;
               int var10006;
               if (var10004 <= 1) {
                  var36 = var24;
                  var32 = var10000;
                  var10006 = var6;
               } else {
                  var27 = var10000;
                  var14 = var10004;
                  if (var10004 <= var6) {
                     break label47;
                  }

                  var36 = var24;
                  var32 = var10000;
                  var10006 = var6;
               }

               while (true) {
                  var36[var10006] = (char)(var36[var10006] ^ var32 ^ switch (var6 % 7) {
                     case 0 -> 52;
                     case 1 -> 89;
                     case 2 -> 68;
                     case 3 -> 90;
                     case 4 -> 94;
                     case 5 -> 7;
                     default -> 61;
                  });
                  var6++;
                  if (var27 == 0) {
                     var10006 = var27;
                     var36 = var20;
                     var32 = var27;
                  } else {
                     if (var14 <= var6) {
                        break;
                     }

                     var36 = var20;
                     var32 = var27;
                     var10006 = var6;
                  }
               }
            }

            String var29 = new String(var20).intern();
            switch (var10002) {
               case 0:
                  var5[var3++] = var29;
                  if ((var8 += var1) >= var4) {
                     a = var5;
                     b = new String[8];
                     return;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var29;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var4 = (var2 = (String).m$$2kDaFOsFxeW06Jh79hJBIqCUYviaCKnxYaL0g5P2UOjGN1RCRN6o2HABdOCr8Jx0zmaFiu0yNeE4CXDHOPqNRT0iCubRZx5rr<"ysNN9CKF84YrG35o3sJk",1832160769>())
                     .length();
                  var1 = 14;
                  var8 = -1;
            }

            var10000 = 73;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }

   public static String a(int var0, int var1) {
      int var2 = (var0 ^ -25609) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 153;
            case 1 -> 16;
            case 2 -> 233;
            case 3 -> 125;
            case 4 -> 203;
            case 5 -> 190;
            case 6 -> 33;
            case 7 -> 38;
            case 8 -> 126;
            case 9 -> 137;
            case 10 -> 229;
            case 11 -> 221;
            case 12 -> 113;
            case 13 -> 19;
            case 14 -> 117;
            case 15 -> 0;
            case 16 -> 157;
            case 17 -> 253;
            case 18 -> 31;
            case 19 -> 236;
            case 20 -> 28;
            case 21 -> 43;
            case 22 -> 47;
            case 23 -> 81;
            case 24 -> 200;
            case 25 -> 207;
            case 26 -> 83;
            case 27 -> 22;
            case 28 -> 77;
            case 29 -> 78;
            case 30 -> 39;
            case 31 -> 107;
            case 32 -> 98;
            case 33 -> 209;
            case 34 -> 50;
            case 35 -> 238;
            case 36 -> 136;
            case 37 -> 191;
            case 38 -> 232;
            case 39 -> 141;
            case 40 -> 227;
            case 41 -> 32;
            case 42 -> 135;
            case 43 -> 89;
            case 44 -> 121;
            case 45 -> 243;
            case 46 -> 220;
            case 47 -> 178;
            case 48 -> 124;
            case 49 -> 186;
            case 50 -> 198;
            case 51 -> 48;
            case 52 -> 181;
            case 53 -> 84;
            case 54 -> 79;
            case 55 -> 23;
            case 56 -> 249;
            case 57 -> 237;
            case 58 -> 111;
            case 59 -> 185;
            case 60 -> 52;
            case 61 -> 162;
            case 62 -> 224;
            case 63 -> 53;
            case 64 -> 85;
            case 65 -> 187;
            case 66 -> 109;
            case 67 -> 62;
            case 68 -> 242;
            case 69 -> 149;
            case 70 -> 114;
            case 71 -> 182;
            case 72 -> 152;
            case 73 -> 241;
            case 74 -> 213;
            case 75 -> 75;
            case 76 -> 230;
            case 77 -> 155;
            case 78 -> 118;
            case 79 -> 188;
            case 80 -> 215;
            case 81 -> 86;
            case 82 -> 37;
            case 83 -> 247;
            case 84 -> 108;
            case 85 -> 154;
            case 86 -> 239;
            case 87 -> 151;
            case 88 -> 148;
            case 89 -> 240;
            case 90 -> 40;
            case 91 -> 143;
            case 92 -> 225;
            case 93 -> 12;
            case 94 -> 24;
            case 95 -> 128;
            case 96 -> 14;
            case 97 -> 218;
            case 98 -> 138;
            case 99 -> 70;
            case 100 -> 72;
            case 101 -> 216;
            case 102 -> 11;
            case 103 -> 183;
            case 104 -> 34;
            case 105 -> 133;
            case 106 -> 4;
            case 107 -> 90;
            case 108 -> 217;
            case 109 -> 170;
            case 110 -> 44;
            case 111 -> 131;
            case 112 -> 192;
            case 113 -> 35;
            case 114 -> 228;
            case 115 -> 102;
            case 116 -> 30;
            case 117 -> 159;
            case 118 -> 87;
            case 119 -> 171;
            case 120 -> 147;
            case 121 -> 66;
            case 122 -> 167;
            case 123 -> 74;
            case 124 -> 176;
            case 125 -> 18;
            case 126 -> 94;
            case 127 -> 250;
            case 128 -> 49;
            case 129 -> 54;
            case 130 -> 119;
            case 131 -> 63;
            case 132 -> 173;
            case 133 -> 91;
            case 134 -> 92;
            case 135 -> 165;
            case 136 -> 132;
            case 137 -> 219;
            case 138 -> 234;
            case 139 -> 25;
            case 140 -> 42;
            case 141 -> 122;
            case 142 -> 251;
            case 143 -> 164;
            case 144 -> 160;
            case 145 -> 156;
            case 146 -> 95;
            case 147 -> 184;
            case 148 -> 127;
            case 149 -> 76;
            case 150 -> 65;
            case 151 -> 130;
            case 152 -> 112;
            case 153 -> 223;
            case 154 -> 197;
            case 155 -> 101;
            case 156 -> 46;
            case 157 -> 196;
            case 158 -> 252;
            case 159 -> 214;
            case 160 -> 110;
            case 161 -> 142;
            case 162 -> 115;
            case 163 -> 41;
            case 164 -> 194;
            case 165 -> 208;
            case 166 -> 158;
            case 167 -> 202;
            case 168 -> 56;
            case 169 -> 104;
            case 170 -> 168;
            case 171 -> 7;
            case 172 -> 17;
            case 173 -> 174;
            case 174 -> 5;
            case 175 -> 45;
            case 176 -> 80;
            case 177 -> 169;
            case 178 -> 201;
            case 179 -> 10;
            case 180 -> 139;
            case 181 -> 61;
            case 182 -> 103;
            case 183 -> 9;
            case 184 -> 254;
            case 185 -> 210;
            case 186 -> 205;
            case 187 -> 58;
            case 188 -> 64;
            case 189 -> 20;
            case 190 -> 69;
            case 191 -> 93;
            case 192 -> 166;
            case 193 -> 206;
            case 194 -> 175;
            case 195 -> 195;
            case 196 -> 3;
            case 197 -> 226;
            case 198 -> 60;
            case 199 -> 116;
            case 200 -> 255;
            case 201 -> 177;
            case 202 -> 189;
            case 203 -> 57;
            case 204 -> 150;
            case 205 -> 244;
            case 206 -> 6;
            case 207 -> 82;
            case 208 -> 212;
            case 209 -> 145;
            case 210 -> 199;
            case 211 -> 36;
            case 212 -> 179;
            case 213 -> 231;
            case 214 -> 59;
            case 215 -> 68;
            case 216 -> 97;
            case 217 -> 123;
            case 218 -> 96;
            case 219 -> 99;
            case 220 -> 105;
            case 221 -> 211;
            case 222 -> 248;
            case 223 -> 1;
            case 224 -> 100;
            case 225 -> 172;
            case 226 -> 163;
            case 227 -> 26;
            case 228 -> 71;
            case 229 -> 222;
            case 230 -> 245;
            case 231 -> 13;
            case 232 -> 140;
            case 233 -> 161;
            case 234 -> 180;
            case 235 -> 15;
            case 236 -> 21;
            case 237 -> 29;
            case 238 -> 204;
            case 239 -> 51;
            case 240 -> 134;
            case 241 -> 120;
            case 242 -> 67;
            case 243 -> 235;
            case 244 -> 129;
            case 245 -> 55;
            case 246 -> 8;
            case 247 -> 193;
            case 248 -> 2;
            case 249 -> 73;
            case 250 -> 27;
            case 251 -> 144;
            case 252 -> 146;
            case 253 -> 246;
            case 254 -> 88;
            default -> 106;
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

   public static int e(long var0) {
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
               case 0 -> 57;
               case 1 -> 58;
               case 2 -> 7;
               case 3 -> 10;
               case 4 -> 0;
               case 5 -> 5;
               case 6 -> 48;
               case 7 -> 40;
               case 8 -> 30;
               case 9 -> 16;
               case 10 -> 27;
               case 11 -> 11;
               case 12 -> 36;
               case 13 -> 23;
               case 14 -> 55;
               case 15 -> 29;
               case 16 -> 60;
               case 17 -> 18;
               case 18 -> 4;
               case 19 -> 3;
               case 20 -> 20;
               case 21 -> 14;
               case 22 -> 26;
               case 23 -> 17;
               case 24 -> 21;
               case 25 -> 33;
               case 26 -> 54;
               case 27 -> 37;
               case 28 -> 8;
               case 29 -> 47;
               case 30 -> 50;
               case 31 -> 52;
               case 32 -> 56;
               case 33 -> 22;
               case 34 -> 39;
               case 35 -> 35;
               case 36 -> 42;
               case 37 -> 59;
               case 38 -> 53;
               case 39 -> 61;
               case 40 -> 12;
               case 41 -> 28;
               case 42 -> 44;
               case 43 -> 2;
               case 44 -> 32;
               case 45 -> 51;
               case 46 -> 46;
               case 47 -> 6;
               case 48 -> 25;
               case 49 -> 9;
               case 50 -> 24;
               case 51 -> 19;
               case 52 -> 45;
               case 53 -> 34;
               case 54 -> 13;
               case 55 -> 43;
               case 56 -> 41;
               case 57 -> 62;
               case 58 -> 63;
               case 59 -> 15;
               case 60 -> 38;
               case 61 -> 31;
               case 62 -> 1;
               default -> 49;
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

   public static void b() {
      e[0] = "(Z\u000219l-\u001529{`\u000bU\u0004%cV6I\u00111z";
      e[1] = void.class;
      f[1] = "java/lang/Void";
      e[2] = "Vs[TY_Z{Z\u001f\u0010WFsXTtCZrs\u0016[]PrB";
      e[3] = "mW'\r\"^a_&FkV}W$\r\u000fBaV\u0005A/TmL";
      e[4] = "'(}sko9 g<\ts>=";
      e[5] = "oA;!3vdN*nRxoE.4";
      e[6] = boolean.class;
      f[6] = "java/lang/Boolean";
      e[7] = "-\u0003dqR\u0015&\fu>/\r5\u000b|w";
      e[8] = "{0\u001c@\u000e\u0007e8\u0006\u000fc\u001d}=\u000fBT\u001b~?\u0019";
      e[9] = "K\u001cRPT\u001cG\u0014S\u001b\u001d\u0014[\u001cQPy\u0000G\u001d~\fA\u0012Q";
      e[10] = int.class;
      f[10] = "java/lang/Integer";
      e[11] = "sJ";
      e[12] = "3i\"L\u0002#6&\u0012D@/";
      e[13] = "\u0005{\u000bI\u0017g\ts\n\u0002^o\u0015{\bI7{\tz";
      e[14] = "\u0018J\u0011<4L\u0013E\u0000sYL\u0013X\u0014";
      e[15] = "`\";#0\u00178`:\\%\b8`3\\0\u0015ba4,0\u00151\u001b";
      e[16] = "nC\u0006\t:\u001egU\u0010\t\u0002@:M!\u001c@T0W/\r`B<Mh]eR:M\u000bX|O*1";
      e[17] = "U\u000e|R].\u0004Q\"Y;(\tT<UZ%\u00152{]Xs\u000fR\"\\Wsn\u000e%YDzVI%\u0005\u0004C";
      e[18] = "D\u001eFaptM\bPaH*\u0010\u0010at\u00139\u0007\rN`HxE\u0001\u00115)*\u0017\u0000\u0018\u000f";
      e[19] = "NEX`~>\u001b\u0006I'\u00024\u0015\u0002E,F8\u000b\u00069f>e\u001e\u001cT7a;\u0015z";
      e[20] = "\th;sNuM\u007fdvqkZd\u0003w\u0003{Igov\u0017aF\u0018:;\u001fj\u000f)3-\tj7";
      e[21] = "\u0007*CF*X\u00023^VVTP1>\u0016nV\u0004w_D<W\rM\u0007Y8U\u0005|\u000eO.U=";
      e[22] = "(\u00127\u0019^FpP6fZP~G\u001b\u0002DwfW?\u001d \r+\u0014b\u000fK]uN3f";
      e[23] = "S)\u0012|-=\u0007 O%Ia\u0013&\f92\f_\"\u0012:p4\u0018\"NzI";
      e[24] = "\u0004G\u001cz\u0013\n@PC\u007f,\u0000[EI@\u0012\tEI[,\u0013\u001d_F$";
      e[25] = "h0udXg<9(=<7#\u0010q9QVd;u\"\u0005n#;)b<";
      e[26] = "%\u000b\"\u0012w. \u0012?\u0002\u000b-v\u0017_B3 &V>\u0010a!/lc\u001an2&T$\u001a2r\u001f";
      e[27] = "?z$rM37~$(1gt&(PJnhAp*\\04 \"x]9\u000e(p,X16-u\u007fR\t5 .\"Pil!!\"1";
      e[28] = "J3,\u001eR?\u0018a-\u0017h3\u000ev(C\u0013\u001f\u0018m&]\u0005\u0015\u001ep,'Uf\u001a2{F\u00074\u001b;A\u001b\r;\b2y\\\rgH\u000b";
      e[29] = "\u0016\u000e\b@\u0007.GQVKa*A^4\u0015\u0000 \u001dSTL\u0001/\u001d2\bK\u0004<\u0014\nOKX|-";
   }

   public static Class f(long var0) {
      Class var3 = null;
      int var2 = e(var0);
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

   public static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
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

   public static Field g(long var0) {
      int var2 = e(var0);
      Object var3 = e[var2];
      if (!(var3 instanceof String)) {
         return (Field)var3;
      } else {
         String var4 = f[var2];
         int var5 = var4.indexOf(8);
         Class var6 = f(Long.parseLong(var4.substring(0, var5), 36));
         int var7 = var4.indexOf(8, ++var5);
         String var8 = var4.substring(var5, var7);
         Class var9 = f(Long.parseLong(var4.substring(++var7), 36));
         Class var10 = var6;

         while (true) {
            Field var11 = c(var10, var8, var9);
            if (var11 != null) {
               e[var2] = var11;
               return var11;
            }

            Class[] var12 = var10.getInterfaces();
            if (var12 != null) {
               for (int var13 = 0; var13 < var12.length; var13++) {
                  var11 = d(var12[var13], var8, var9);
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
               var10 = f(357045663733676L);
            }
         }
      }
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

   public static Method h(long var0) {
      int var2 = e(var0);
      Object var3 = e[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      } else {
         String var4 = f[var2];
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
               e[var2] = var24;
               return var24;
            }

            if (var21.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var21 = var21.getSuperclass()) == null) {
               var21 = f(357045663733676L);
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
               var21 = f(357045663733676L);
            }
         }
      }
   }

   public static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4) {
      char var6 = var2.charAt(0);
      Object var7 = null;
      Field var8 = null;
      Method var9 = null;

      try {
         if (var6 != 200 && var6 != 241 && var6 != 'Z' && var6 != 'y') {
            var9 = h(var4);
            Class var15 = var9.getDeclaringClass();
            String var17 = var9.getName();
            MethodType var18 = MethodType.methodType(var9.getReturnType(), var9.getParameterTypes());
            if (var6 == 'H') {
               var7 = var0.findVirtual(var15, var17, var18);
            } else if (var6 == 255) {
               var7 = var0.findStatic(var15, var17, var18);
            } else {
               var7 = var0.findSpecial(var15, var17, var18, var15);
            }
         } else {
            var8 = g(var4);
            Class var10 = var8.getDeclaringClass();
            String var16 = var8.getName();
            Class var12 = var8.getType();
            if (var6 == 200) {
               var7 = var0.findGetter(var10, var16, var12);
            } else if (var6 == 241) {
               var7 = var0.findSetter(var10, var16, var12);
            } else if (var6 == 'Z') {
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
            "me/mioclient/m$$DhxGfE6KCcCy0RslZwkpmunUE9LNJXsVqrhIIawN6kt9SqlbfaofLUhjJBvG1XZC1d8yJkxHF7Iavp6pNSdKlg8K2kmeaXtrU$2"
               + " : "
               + var1
               + " : "
               + var2.toString(),
            var5
         );
      }
   }

   public static String m$$2kDaFOsFxeW06Jh79hJBIqCUYviaCKnxYaL0g5P2UOjGN1RCRN6o2HABdOCr8Jx0zmaFiu0yNeE4CXDHOPqNRT0iCubRZx5rr(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])c5dTOPIoKYHlg1kptMhOnLQynW6NLvDrpHtETrLNXPAjQ4hP6jxIbCphyVULsZGKECPuXYawZA6I9xGLVpuh4lH4oW7iwpOEr.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-112, 83, -17, 114, -29, -58, -81, 121, -34, 89, -114, 38};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 12];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
