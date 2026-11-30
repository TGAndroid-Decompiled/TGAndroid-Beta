package defpackage;
public final class wb4 {
    public static final wb4 b;
    public static final wb4 c;
    public static final wb4[] d;
    public static final wb4[] e;
    public final byte a;
    wb4 EF0;

    static {
        hx5 hx5Var = hx5.DOUBLE;
        wb4 wb4Var = new wb4("DOUBLE", 0, 0, 1, hx5Var);
        hx5 hx5Var2 = hx5.FLOAT;
        wb4 wb4Var2 = new wb4("FLOAT", 1, 1, 1, hx5Var2);
        hx5 hx5Var3 = hx5.LONG;
        wb4 wb4Var3 = new wb4("INT64", 2, 2, 1, hx5Var3);
        wb4 wb4Var4 = new wb4("UINT64", 3, 3, 1, hx5Var3);
        hx5 hx5Var4 = hx5.INT;
        wb4 wb4Var5 = new wb4("INT32", 4, 4, 1, hx5Var4);
        wb4 wb4Var6 = new wb4("FIXED64", 5, 5, 1, hx5Var3);
        wb4 wb4Var7 = new wb4("FIXED32", 6, 6, 1, hx5Var4);
        hx5 hx5Var5 = hx5.BOOLEAN;
        wb4 wb4Var8 = new wb4("BOOL", 7, 7, 1, hx5Var5);
        hx5 hx5Var6 = hx5.STRING;
        wb4 wb4Var9 = new wb4("STRING", 8, 8, 1, hx5Var6);
        hx5 hx5Var7 = hx5.MESSAGE;
        wb4 wb4Var10 = new wb4("MESSAGE", 9, 9, 1, hx5Var7);
        hx5 hx5Var8 = hx5.BYTE_STRING;
        wb4 wb4Var11 = new wb4("BYTES", 10, 10, 1, hx5Var8);
        wb4 wb4Var12 = new wb4("UINT32", 11, 11, 1, hx5Var4);
        hx5 hx5Var9 = hx5.ENUM;
        wb4 wb4Var13 = new wb4("ENUM", 12, 12, 1, hx5Var9);
        wb4 wb4Var14 = new wb4("SFIXED32", 13, 13, 1, hx5Var4);
        wb4 wb4Var15 = new wb4("SFIXED64", 14, 14, 1, hx5Var3);
        wb4 wb4Var16 = new wb4("SINT32", 15, 15, 1, hx5Var4);
        wb4 wb4Var17 = new wb4("SINT64", 16, 16, 1, hx5Var3);
        wb4 wb4Var18 = new wb4("GROUP", 17, 17, 1, hx5Var7);
        wb4 wb4Var19 = new wb4("DOUBLE_LIST", 18, 18, 2, hx5Var);
        wb4 wb4Var20 = new wb4("FLOAT_LIST", 19, 19, 2, hx5Var2);
        wb4 wb4Var21 = new wb4("INT64_LIST", 20, 20, 2, hx5Var3);
        wb4 wb4Var22 = new wb4("UINT64_LIST", 21, 21, 2, hx5Var3);
        wb4 wb4Var23 = new wb4("INT32_LIST", 22, 22, 2, hx5Var4);
        wb4 wb4Var24 = new wb4("FIXED64_LIST", 23, 23, 2, hx5Var3);
        wb4 wb4Var25 = new wb4("FIXED32_LIST", 24, 24, 2, hx5Var4);
        wb4 wb4Var26 = new wb4("BOOL_LIST", 25, 25, 2, hx5Var5);
        wb4 wb4Var27 = new wb4("STRING_LIST", 26, 26, 2, hx5Var6);
        wb4 wb4Var28 = new wb4("MESSAGE_LIST", 27, 27, 2, hx5Var7);
        wb4 wb4Var29 = new wb4("BYTES_LIST", 28, 28, 2, hx5Var8);
        wb4 wb4Var30 = new wb4("UINT32_LIST", 29, 29, 2, hx5Var4);
        wb4 wb4Var31 = new wb4("ENUM_LIST", 30, 30, 2, hx5Var9);
        wb4 wb4Var32 = new wb4("SFIXED32_LIST", 31, 31, 2, hx5Var4);
        wb4 wb4Var33 = new wb4("SFIXED64_LIST", 32, 32, 2, hx5Var3);
        wb4 wb4Var34 = new wb4("SINT32_LIST", 33, 33, 2, hx5Var4);
        wb4 wb4Var35 = new wb4("SINT64_LIST", 34, 34, 2, hx5Var3);
        wb4 wb4Var36 = new wb4("DOUBLE_LIST_PACKED", 35, 35, 3, hx5Var);
        b = wb4Var36;
        wb4 wb4Var37 = new wb4("FLOAT_LIST_PACKED", 36, 36, 3, hx5Var2);
        wb4 wb4Var38 = new wb4("INT64_LIST_PACKED", 37, 37, 3, hx5Var3);
        wb4 wb4Var39 = new wb4("UINT64_LIST_PACKED", 38, 38, 3, hx5Var3);
        wb4 wb4Var40 = new wb4("INT32_LIST_PACKED", 39, 39, 3, hx5Var4);
        wb4 wb4Var41 = new wb4("FIXED64_LIST_PACKED", 40, 40, 3, hx5Var3);
        wb4 wb4Var42 = new wb4("FIXED32_LIST_PACKED", 41, 41, 3, hx5Var4);
        wb4 wb4Var43 = new wb4("BOOL_LIST_PACKED", 42, 42, 3, hx5Var5);
        wb4 wb4Var44 = new wb4("UINT32_LIST_PACKED", 43, 43, 3, hx5Var4);
        wb4 wb4Var45 = new wb4("ENUM_LIST_PACKED", 44, 44, 3, hx5Var9);
        wb4 wb4Var46 = new wb4("SFIXED32_LIST_PACKED", 45, 45, 3, hx5Var4);
        wb4 wb4Var47 = new wb4("SFIXED64_LIST_PACKED", 46, 46, 3, hx5Var3);
        wb4 wb4Var48 = new wb4("SINT32_LIST_PACKED", 47, 47, 3, hx5Var4);
        wb4 wb4Var49 = new wb4("SINT64_LIST_PACKED", 48, 48, 3, hx5Var3);
        c = wb4Var49;
        e = new wb4[]{wb4Var, wb4Var2, wb4Var3, wb4Var4, wb4Var5, wb4Var6, wb4Var7, wb4Var8, wb4Var9, wb4Var10, wb4Var11, wb4Var12, wb4Var13, wb4Var14, wb4Var15, wb4Var16, wb4Var17, wb4Var18, wb4Var19, wb4Var20, wb4Var21, wb4Var22, wb4Var23, wb4Var24, wb4Var25, wb4Var26, wb4Var27, wb4Var28, wb4Var29, wb4Var30, wb4Var31, wb4Var32, wb4Var33, wb4Var34, wb4Var35, wb4Var36, wb4Var37, wb4Var38, wb4Var39, wb4Var40, wb4Var41, wb4Var42, wb4Var43, wb4Var44, wb4Var45, wb4Var46, wb4Var47, wb4Var48, wb4Var49, new wb4("GROUP_LIST", 49, 49, 2, hx5Var7), new wb4("MAP", 50, 50, 4, hx5.VOID)};
        wb4[] values = values();
        d = new wb4[values.length];
        for (wb4 wb4Var50 : values) {
            d[wb4Var50.a] = wb4Var50;
        }
    }

    public wb4(String str, int i, int i2, int i3, hx5 hx5Var) {
        this.a = i2;
        int F = tn8.F(i3);
        if (F != 1) {
            if (F == 3) {
                Class cls = hx5Var.a;
            }
        } else {
            Class cls2 = hx5Var.a;
        }
        if (i3 == 1) {
            hx5Var.ordinal();
        }
    }

    public static wb4 valueOf(String str) {
        return (wb4) Enum.valueOf(wb4.class, str);
    }

    public static wb4[] values() {
        return (wb4[]) e.clone();
    }
}
