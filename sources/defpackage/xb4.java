package defpackage;
public final class xb4 {
    public static final xb4 b;
    public static final xb4 c;
    public static final xb4[] d;
    public static final xb4[] e;
    public final byte a;
    xb4 EF0;

    static {
        zw5 zw5Var = zw5.DOUBLE;
        xb4 xb4Var = new xb4("DOUBLE", 0, 0, 1, zw5Var);
        zw5 zw5Var2 = zw5.FLOAT;
        xb4 xb4Var2 = new xb4("FLOAT", 1, 1, 1, zw5Var2);
        zw5 zw5Var3 = zw5.LONG;
        xb4 xb4Var3 = new xb4("INT64", 2, 2, 1, zw5Var3);
        xb4 xb4Var4 = new xb4("UINT64", 3, 3, 1, zw5Var3);
        zw5 zw5Var4 = zw5.INT;
        xb4 xb4Var5 = new xb4("INT32", 4, 4, 1, zw5Var4);
        xb4 xb4Var6 = new xb4("FIXED64", 5, 5, 1, zw5Var3);
        xb4 xb4Var7 = new xb4("FIXED32", 6, 6, 1, zw5Var4);
        zw5 zw5Var5 = zw5.BOOLEAN;
        xb4 xb4Var8 = new xb4("BOOL", 7, 7, 1, zw5Var5);
        zw5 zw5Var6 = zw5.STRING;
        xb4 xb4Var9 = new xb4("STRING", 8, 8, 1, zw5Var6);
        zw5 zw5Var7 = zw5.MESSAGE;
        xb4 xb4Var10 = new xb4("MESSAGE", 9, 9, 1, zw5Var7);
        zw5 zw5Var8 = zw5.BYTE_STRING;
        xb4 xb4Var11 = new xb4("BYTES", 10, 10, 1, zw5Var8);
        xb4 xb4Var12 = new xb4("UINT32", 11, 11, 1, zw5Var4);
        zw5 zw5Var9 = zw5.ENUM;
        xb4 xb4Var13 = new xb4("ENUM", 12, 12, 1, zw5Var9);
        xb4 xb4Var14 = new xb4("SFIXED32", 13, 13, 1, zw5Var4);
        xb4 xb4Var15 = new xb4("SFIXED64", 14, 14, 1, zw5Var3);
        xb4 xb4Var16 = new xb4("SINT32", 15, 15, 1, zw5Var4);
        xb4 xb4Var17 = new xb4("SINT64", 16, 16, 1, zw5Var3);
        xb4 xb4Var18 = new xb4("GROUP", 17, 17, 1, zw5Var7);
        xb4 xb4Var19 = new xb4("DOUBLE_LIST", 18, 18, 2, zw5Var);
        xb4 xb4Var20 = new xb4("FLOAT_LIST", 19, 19, 2, zw5Var2);
        xb4 xb4Var21 = new xb4("INT64_LIST", 20, 20, 2, zw5Var3);
        xb4 xb4Var22 = new xb4("UINT64_LIST", 21, 21, 2, zw5Var3);
        xb4 xb4Var23 = new xb4("INT32_LIST", 22, 22, 2, zw5Var4);
        xb4 xb4Var24 = new xb4("FIXED64_LIST", 23, 23, 2, zw5Var3);
        xb4 xb4Var25 = new xb4("FIXED32_LIST", 24, 24, 2, zw5Var4);
        xb4 xb4Var26 = new xb4("BOOL_LIST", 25, 25, 2, zw5Var5);
        xb4 xb4Var27 = new xb4("STRING_LIST", 26, 26, 2, zw5Var6);
        xb4 xb4Var28 = new xb4("MESSAGE_LIST", 27, 27, 2, zw5Var7);
        xb4 xb4Var29 = new xb4("BYTES_LIST", 28, 28, 2, zw5Var8);
        xb4 xb4Var30 = new xb4("UINT32_LIST", 29, 29, 2, zw5Var4);
        xb4 xb4Var31 = new xb4("ENUM_LIST", 30, 30, 2, zw5Var9);
        xb4 xb4Var32 = new xb4("SFIXED32_LIST", 31, 31, 2, zw5Var4);
        xb4 xb4Var33 = new xb4("SFIXED64_LIST", 32, 32, 2, zw5Var3);
        xb4 xb4Var34 = new xb4("SINT32_LIST", 33, 33, 2, zw5Var4);
        xb4 xb4Var35 = new xb4("SINT64_LIST", 34, 34, 2, zw5Var3);
        xb4 xb4Var36 = new xb4("DOUBLE_LIST_PACKED", 35, 35, 3, zw5Var);
        b = xb4Var36;
        xb4 xb4Var37 = new xb4("FLOAT_LIST_PACKED", 36, 36, 3, zw5Var2);
        xb4 xb4Var38 = new xb4("INT64_LIST_PACKED", 37, 37, 3, zw5Var3);
        xb4 xb4Var39 = new xb4("UINT64_LIST_PACKED", 38, 38, 3, zw5Var3);
        xb4 xb4Var40 = new xb4("INT32_LIST_PACKED", 39, 39, 3, zw5Var4);
        xb4 xb4Var41 = new xb4("FIXED64_LIST_PACKED", 40, 40, 3, zw5Var3);
        xb4 xb4Var42 = new xb4("FIXED32_LIST_PACKED", 41, 41, 3, zw5Var4);
        xb4 xb4Var43 = new xb4("BOOL_LIST_PACKED", 42, 42, 3, zw5Var5);
        xb4 xb4Var44 = new xb4("UINT32_LIST_PACKED", 43, 43, 3, zw5Var4);
        xb4 xb4Var45 = new xb4("ENUM_LIST_PACKED", 44, 44, 3, zw5Var9);
        xb4 xb4Var46 = new xb4("SFIXED32_LIST_PACKED", 45, 45, 3, zw5Var4);
        xb4 xb4Var47 = new xb4("SFIXED64_LIST_PACKED", 46, 46, 3, zw5Var3);
        xb4 xb4Var48 = new xb4("SINT32_LIST_PACKED", 47, 47, 3, zw5Var4);
        xb4 xb4Var49 = new xb4("SINT64_LIST_PACKED", 48, 48, 3, zw5Var3);
        c = xb4Var49;
        e = new xb4[]{xb4Var, xb4Var2, xb4Var3, xb4Var4, xb4Var5, xb4Var6, xb4Var7, xb4Var8, xb4Var9, xb4Var10, xb4Var11, xb4Var12, xb4Var13, xb4Var14, xb4Var15, xb4Var16, xb4Var17, xb4Var18, xb4Var19, xb4Var20, xb4Var21, xb4Var22, xb4Var23, xb4Var24, xb4Var25, xb4Var26, xb4Var27, xb4Var28, xb4Var29, xb4Var30, xb4Var31, xb4Var32, xb4Var33, xb4Var34, xb4Var35, xb4Var36, xb4Var37, xb4Var38, xb4Var39, xb4Var40, xb4Var41, xb4Var42, xb4Var43, xb4Var44, xb4Var45, xb4Var46, xb4Var47, xb4Var48, xb4Var49, new xb4("GROUP_LIST", 49, 49, 2, zw5Var7), new xb4("MAP", 50, 50, 4, zw5.VOID)};
        xb4[] values = values();
        d = new xb4[values.length];
        for (xb4 xb4Var50 : values) {
            d[xb4Var50.a] = xb4Var50;
        }
    }

    public xb4(String str, int i, int i2, int i3, zw5 zw5Var) {
        this.a = i2;
        int F = um8.F(i3);
        if (F != 1) {
            if (F == 3) {
                Class cls = zw5Var.a;
            }
        } else {
            Class cls2 = zw5Var.a;
        }
        if (i3 == 1) {
            zw5Var.ordinal();
        }
    }

    public static xb4 valueOf(String str) {
        return (xb4) Enum.valueOf(xb4.class, str);
    }

    public static xb4[] values() {
        return (xb4[]) e.clone();
    }
}
