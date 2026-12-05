package defpackage;
public final class wye {
    public static final wye b;
    public static final wye c;
    public static final wye[] d;
    public static final wye[] e;
    public final byte a;
    wye EF0;

    static {
        n2f n2fVar = n2f.DOUBLE;
        wye wyeVar = new wye("DOUBLE", 0, 0, 1, n2fVar);
        n2f n2fVar2 = n2f.FLOAT;
        wye wyeVar2 = new wye("FLOAT", 1, 1, 1, n2fVar2);
        n2f n2fVar3 = n2f.LONG;
        wye wyeVar3 = new wye("INT64", 2, 2, 1, n2fVar3);
        wye wyeVar4 = new wye("UINT64", 3, 3, 1, n2fVar3);
        n2f n2fVar4 = n2f.INT;
        wye wyeVar5 = new wye("INT32", 4, 4, 1, n2fVar4);
        wye wyeVar6 = new wye("FIXED64", 5, 5, 1, n2fVar3);
        wye wyeVar7 = new wye("FIXED32", 6, 6, 1, n2fVar4);
        n2f n2fVar5 = n2f.BOOLEAN;
        wye wyeVar8 = new wye("BOOL", 7, 7, 1, n2fVar5);
        n2f n2fVar6 = n2f.STRING;
        wye wyeVar9 = new wye("STRING", 8, 8, 1, n2fVar6);
        n2f n2fVar7 = n2f.MESSAGE;
        wye wyeVar10 = new wye("MESSAGE", 9, 9, 1, n2fVar7);
        n2f n2fVar8 = n2f.BYTE_STRING;
        wye wyeVar11 = new wye("BYTES", 10, 10, 1, n2fVar8);
        wye wyeVar12 = new wye("UINT32", 11, 11, 1, n2fVar4);
        n2f n2fVar9 = n2f.ENUM;
        wye wyeVar13 = new wye("ENUM", 12, 12, 1, n2fVar9);
        wye wyeVar14 = new wye("SFIXED32", 13, 13, 1, n2fVar4);
        wye wyeVar15 = new wye("SFIXED64", 14, 14, 1, n2fVar3);
        wye wyeVar16 = new wye("SINT32", 15, 15, 1, n2fVar4);
        wye wyeVar17 = new wye("SINT64", 16, 16, 1, n2fVar3);
        wye wyeVar18 = new wye("GROUP", 17, 17, 1, n2fVar7);
        wye wyeVar19 = new wye("DOUBLE_LIST", 18, 18, 2, n2fVar);
        wye wyeVar20 = new wye("FLOAT_LIST", 19, 19, 2, n2fVar2);
        wye wyeVar21 = new wye("INT64_LIST", 20, 20, 2, n2fVar3);
        wye wyeVar22 = new wye("UINT64_LIST", 21, 21, 2, n2fVar3);
        wye wyeVar23 = new wye("INT32_LIST", 22, 22, 2, n2fVar4);
        wye wyeVar24 = new wye("FIXED64_LIST", 23, 23, 2, n2fVar3);
        wye wyeVar25 = new wye("FIXED32_LIST", 24, 24, 2, n2fVar4);
        wye wyeVar26 = new wye("BOOL_LIST", 25, 25, 2, n2fVar5);
        wye wyeVar27 = new wye("STRING_LIST", 26, 26, 2, n2fVar6);
        wye wyeVar28 = new wye("MESSAGE_LIST", 27, 27, 2, n2fVar7);
        wye wyeVar29 = new wye("BYTES_LIST", 28, 28, 2, n2fVar8);
        wye wyeVar30 = new wye("UINT32_LIST", 29, 29, 2, n2fVar4);
        wye wyeVar31 = new wye("ENUM_LIST", 30, 30, 2, n2fVar9);
        wye wyeVar32 = new wye("SFIXED32_LIST", 31, 31, 2, n2fVar4);
        wye wyeVar33 = new wye("SFIXED64_LIST", 32, 32, 2, n2fVar3);
        wye wyeVar34 = new wye("SINT32_LIST", 33, 33, 2, n2fVar4);
        wye wyeVar35 = new wye("SINT64_LIST", 34, 34, 2, n2fVar3);
        wye wyeVar36 = new wye("DOUBLE_LIST_PACKED", 35, 35, 3, n2fVar);
        b = wyeVar36;
        wye wyeVar37 = new wye("FLOAT_LIST_PACKED", 36, 36, 3, n2fVar2);
        wye wyeVar38 = new wye("INT64_LIST_PACKED", 37, 37, 3, n2fVar3);
        wye wyeVar39 = new wye("UINT64_LIST_PACKED", 38, 38, 3, n2fVar3);
        wye wyeVar40 = new wye("INT32_LIST_PACKED", 39, 39, 3, n2fVar4);
        wye wyeVar41 = new wye("FIXED64_LIST_PACKED", 40, 40, 3, n2fVar3);
        wye wyeVar42 = new wye("FIXED32_LIST_PACKED", 41, 41, 3, n2fVar4);
        wye wyeVar43 = new wye("BOOL_LIST_PACKED", 42, 42, 3, n2fVar5);
        wye wyeVar44 = new wye("UINT32_LIST_PACKED", 43, 43, 3, n2fVar4);
        wye wyeVar45 = new wye("ENUM_LIST_PACKED", 44, 44, 3, n2fVar9);
        wye wyeVar46 = new wye("SFIXED32_LIST_PACKED", 45, 45, 3, n2fVar4);
        wye wyeVar47 = new wye("SFIXED64_LIST_PACKED", 46, 46, 3, n2fVar3);
        wye wyeVar48 = new wye("SINT32_LIST_PACKED", 47, 47, 3, n2fVar4);
        wye wyeVar49 = new wye("SINT64_LIST_PACKED", 48, 48, 3, n2fVar3);
        c = wyeVar49;
        e = new wye[]{wyeVar, wyeVar2, wyeVar3, wyeVar4, wyeVar5, wyeVar6, wyeVar7, wyeVar8, wyeVar9, wyeVar10, wyeVar11, wyeVar12, wyeVar13, wyeVar14, wyeVar15, wyeVar16, wyeVar17, wyeVar18, wyeVar19, wyeVar20, wyeVar21, wyeVar22, wyeVar23, wyeVar24, wyeVar25, wyeVar26, wyeVar27, wyeVar28, wyeVar29, wyeVar30, wyeVar31, wyeVar32, wyeVar33, wyeVar34, wyeVar35, wyeVar36, wyeVar37, wyeVar38, wyeVar39, wyeVar40, wyeVar41, wyeVar42, wyeVar43, wyeVar44, wyeVar45, wyeVar46, wyeVar47, wyeVar48, wyeVar49, new wye("GROUP_LIST", 49, 49, 2, n2fVar7), new wye("MAP", 50, 50, 4, n2f.VOID)};
        wye[] values = values();
        d = new wye[values.length];
        for (wye wyeVar50 : values) {
            d[wyeVar50.a] = wyeVar50;
        }
    }

    public wye(String str, int i, int i2, int i3, n2f n2fVar) {
        this.a = i2;
        int i4 = gze.a[xq8.F(i3)];
        if (i4 != 1) {
            if (i4 == 2) {
                Class cls = n2fVar.a;
            }
        } else {
            Class cls2 = n2fVar.a;
        }
        if (i3 == 1) {
            int i5 = gze.b[n2fVar.ordinal()];
        }
    }

    public static wye[] values() {
        return (wye[]) e.clone();
    }
}
