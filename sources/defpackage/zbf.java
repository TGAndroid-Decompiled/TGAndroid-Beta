package defpackage;
public final class zbf {
    public static final zbf b;
    public static final zbf c;
    public static final zbf[] d;
    public static final zbf[] e;
    public final byte a;
    zbf EF0;

    static {
        qff qffVar = qff.DOUBLE;
        zbf zbfVar = new zbf("DOUBLE", 0, 0, 1, qffVar);
        qff qffVar2 = qff.FLOAT;
        zbf zbfVar2 = new zbf("FLOAT", 1, 1, 1, qffVar2);
        qff qffVar3 = qff.LONG;
        zbf zbfVar3 = new zbf("INT64", 2, 2, 1, qffVar3);
        zbf zbfVar4 = new zbf("UINT64", 3, 3, 1, qffVar3);
        qff qffVar4 = qff.INT;
        zbf zbfVar5 = new zbf("INT32", 4, 4, 1, qffVar4);
        zbf zbfVar6 = new zbf("FIXED64", 5, 5, 1, qffVar3);
        zbf zbfVar7 = new zbf("FIXED32", 6, 6, 1, qffVar4);
        qff qffVar5 = qff.BOOLEAN;
        zbf zbfVar8 = new zbf("BOOL", 7, 7, 1, qffVar5);
        qff qffVar6 = qff.STRING;
        zbf zbfVar9 = new zbf("STRING", 8, 8, 1, qffVar6);
        qff qffVar7 = qff.MESSAGE;
        zbf zbfVar10 = new zbf("MESSAGE", 9, 9, 1, qffVar7);
        qff qffVar8 = qff.BYTE_STRING;
        zbf zbfVar11 = new zbf("BYTES", 10, 10, 1, qffVar8);
        zbf zbfVar12 = new zbf("UINT32", 11, 11, 1, qffVar4);
        qff qffVar9 = qff.ENUM;
        zbf zbfVar13 = new zbf("ENUM", 12, 12, 1, qffVar9);
        zbf zbfVar14 = new zbf("SFIXED32", 13, 13, 1, qffVar4);
        zbf zbfVar15 = new zbf("SFIXED64", 14, 14, 1, qffVar3);
        zbf zbfVar16 = new zbf("SINT32", 15, 15, 1, qffVar4);
        zbf zbfVar17 = new zbf("SINT64", 16, 16, 1, qffVar3);
        zbf zbfVar18 = new zbf("GROUP", 17, 17, 1, qffVar7);
        zbf zbfVar19 = new zbf("DOUBLE_LIST", 18, 18, 2, qffVar);
        zbf zbfVar20 = new zbf("FLOAT_LIST", 19, 19, 2, qffVar2);
        zbf zbfVar21 = new zbf("INT64_LIST", 20, 20, 2, qffVar3);
        zbf zbfVar22 = new zbf("UINT64_LIST", 21, 21, 2, qffVar3);
        zbf zbfVar23 = new zbf("INT32_LIST", 22, 22, 2, qffVar4);
        zbf zbfVar24 = new zbf("FIXED64_LIST", 23, 23, 2, qffVar3);
        zbf zbfVar25 = new zbf("FIXED32_LIST", 24, 24, 2, qffVar4);
        zbf zbfVar26 = new zbf("BOOL_LIST", 25, 25, 2, qffVar5);
        zbf zbfVar27 = new zbf("STRING_LIST", 26, 26, 2, qffVar6);
        zbf zbfVar28 = new zbf("MESSAGE_LIST", 27, 27, 2, qffVar7);
        zbf zbfVar29 = new zbf("BYTES_LIST", 28, 28, 2, qffVar8);
        zbf zbfVar30 = new zbf("UINT32_LIST", 29, 29, 2, qffVar4);
        zbf zbfVar31 = new zbf("ENUM_LIST", 30, 30, 2, qffVar9);
        zbf zbfVar32 = new zbf("SFIXED32_LIST", 31, 31, 2, qffVar4);
        zbf zbfVar33 = new zbf("SFIXED64_LIST", 32, 32, 2, qffVar3);
        zbf zbfVar34 = new zbf("SINT32_LIST", 33, 33, 2, qffVar4);
        zbf zbfVar35 = new zbf("SINT64_LIST", 34, 34, 2, qffVar3);
        zbf zbfVar36 = new zbf("DOUBLE_LIST_PACKED", 35, 35, 3, qffVar);
        b = zbfVar36;
        zbf zbfVar37 = new zbf("FLOAT_LIST_PACKED", 36, 36, 3, qffVar2);
        zbf zbfVar38 = new zbf("INT64_LIST_PACKED", 37, 37, 3, qffVar3);
        zbf zbfVar39 = new zbf("UINT64_LIST_PACKED", 38, 38, 3, qffVar3);
        zbf zbfVar40 = new zbf("INT32_LIST_PACKED", 39, 39, 3, qffVar4);
        zbf zbfVar41 = new zbf("FIXED64_LIST_PACKED", 40, 40, 3, qffVar3);
        zbf zbfVar42 = new zbf("FIXED32_LIST_PACKED", 41, 41, 3, qffVar4);
        zbf zbfVar43 = new zbf("BOOL_LIST_PACKED", 42, 42, 3, qffVar5);
        zbf zbfVar44 = new zbf("UINT32_LIST_PACKED", 43, 43, 3, qffVar4);
        zbf zbfVar45 = new zbf("ENUM_LIST_PACKED", 44, 44, 3, qffVar9);
        zbf zbfVar46 = new zbf("SFIXED32_LIST_PACKED", 45, 45, 3, qffVar4);
        zbf zbfVar47 = new zbf("SFIXED64_LIST_PACKED", 46, 46, 3, qffVar3);
        zbf zbfVar48 = new zbf("SINT32_LIST_PACKED", 47, 47, 3, qffVar4);
        zbf zbfVar49 = new zbf("SINT64_LIST_PACKED", 48, 48, 3, qffVar3);
        c = zbfVar49;
        e = new zbf[]{zbfVar, zbfVar2, zbfVar3, zbfVar4, zbfVar5, zbfVar6, zbfVar7, zbfVar8, zbfVar9, zbfVar10, zbfVar11, zbfVar12, zbfVar13, zbfVar14, zbfVar15, zbfVar16, zbfVar17, zbfVar18, zbfVar19, zbfVar20, zbfVar21, zbfVar22, zbfVar23, zbfVar24, zbfVar25, zbfVar26, zbfVar27, zbfVar28, zbfVar29, zbfVar30, zbfVar31, zbfVar32, zbfVar33, zbfVar34, zbfVar35, zbfVar36, zbfVar37, zbfVar38, zbfVar39, zbfVar40, zbfVar41, zbfVar42, zbfVar43, zbfVar44, zbfVar45, zbfVar46, zbfVar47, zbfVar48, zbfVar49, new zbf("GROUP_LIST", 49, 49, 2, qffVar7), new zbf("MAP", 50, 50, 4, qff.VOID)};
        zbf[] values = values();
        d = new zbf[values.length];
        for (zbf zbfVar50 : values) {
            d[zbfVar50.a] = zbfVar50;
        }
    }

    public zbf(String str, int i, int i2, int i3, qff qffVar) {
        this.a = i2;
        int i4 = jcf.a[wz8.F(i3)];
        if (i4 != 1) {
            if (i4 == 2) {
                Class cls = qffVar.a;
            }
        } else {
            Class cls2 = qffVar.a;
        }
        if (i3 == 1) {
            int i5 = jcf.b[qffVar.ordinal()];
        }
    }

    public static zbf[] values() {
        return (zbf[]) e.clone();
    }
}
