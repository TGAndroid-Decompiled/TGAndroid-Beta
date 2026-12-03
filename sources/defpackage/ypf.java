package defpackage;
public final class ypf {
    public static final ypf b;
    public static final ypf c;
    public static final ypf[] d;
    public static final ypf[] e;
    public final byte a;
    ypf EF0;

    static {
        tqf tqfVar = tqf.DOUBLE;
        ypf ypfVar = new ypf("DOUBLE", 0, 0, 1, tqfVar);
        tqf tqfVar2 = tqf.FLOAT;
        ypf ypfVar2 = new ypf("FLOAT", 1, 1, 1, tqfVar2);
        tqf tqfVar3 = tqf.LONG;
        ypf ypfVar3 = new ypf("INT64", 2, 2, 1, tqfVar3);
        ypf ypfVar4 = new ypf("UINT64", 3, 3, 1, tqfVar3);
        tqf tqfVar4 = tqf.INT;
        ypf ypfVar5 = new ypf("INT32", 4, 4, 1, tqfVar4);
        ypf ypfVar6 = new ypf("FIXED64", 5, 5, 1, tqfVar3);
        ypf ypfVar7 = new ypf("FIXED32", 6, 6, 1, tqfVar4);
        tqf tqfVar5 = tqf.BOOLEAN;
        ypf ypfVar8 = new ypf("BOOL", 7, 7, 1, tqfVar5);
        tqf tqfVar6 = tqf.STRING;
        ypf ypfVar9 = new ypf("STRING", 8, 8, 1, tqfVar6);
        tqf tqfVar7 = tqf.MESSAGE;
        ypf ypfVar10 = new ypf("MESSAGE", 9, 9, 1, tqfVar7);
        tqf tqfVar8 = tqf.BYTE_STRING;
        ypf ypfVar11 = new ypf("BYTES", 10, 10, 1, tqfVar8);
        ypf ypfVar12 = new ypf("UINT32", 11, 11, 1, tqfVar4);
        tqf tqfVar9 = tqf.ENUM;
        ypf ypfVar13 = new ypf("ENUM", 12, 12, 1, tqfVar9);
        ypf ypfVar14 = new ypf("SFIXED32", 13, 13, 1, tqfVar4);
        ypf ypfVar15 = new ypf("SFIXED64", 14, 14, 1, tqfVar3);
        ypf ypfVar16 = new ypf("SINT32", 15, 15, 1, tqfVar4);
        ypf ypfVar17 = new ypf("SINT64", 16, 16, 1, tqfVar3);
        ypf ypfVar18 = new ypf("GROUP", 17, 17, 1, tqfVar7);
        ypf ypfVar19 = new ypf("DOUBLE_LIST", 18, 18, 2, tqfVar);
        ypf ypfVar20 = new ypf("FLOAT_LIST", 19, 19, 2, tqfVar2);
        ypf ypfVar21 = new ypf("INT64_LIST", 20, 20, 2, tqfVar3);
        ypf ypfVar22 = new ypf("UINT64_LIST", 21, 21, 2, tqfVar3);
        ypf ypfVar23 = new ypf("INT32_LIST", 22, 22, 2, tqfVar4);
        ypf ypfVar24 = new ypf("FIXED64_LIST", 23, 23, 2, tqfVar3);
        ypf ypfVar25 = new ypf("FIXED32_LIST", 24, 24, 2, tqfVar4);
        ypf ypfVar26 = new ypf("BOOL_LIST", 25, 25, 2, tqfVar5);
        ypf ypfVar27 = new ypf("STRING_LIST", 26, 26, 2, tqfVar6);
        ypf ypfVar28 = new ypf("MESSAGE_LIST", 27, 27, 2, tqfVar7);
        ypf ypfVar29 = new ypf("BYTES_LIST", 28, 28, 2, tqfVar8);
        ypf ypfVar30 = new ypf("UINT32_LIST", 29, 29, 2, tqfVar4);
        ypf ypfVar31 = new ypf("ENUM_LIST", 30, 30, 2, tqfVar9);
        ypf ypfVar32 = new ypf("SFIXED32_LIST", 31, 31, 2, tqfVar4);
        ypf ypfVar33 = new ypf("SFIXED64_LIST", 32, 32, 2, tqfVar3);
        ypf ypfVar34 = new ypf("SINT32_LIST", 33, 33, 2, tqfVar4);
        ypf ypfVar35 = new ypf("SINT64_LIST", 34, 34, 2, tqfVar3);
        ypf ypfVar36 = new ypf("DOUBLE_LIST_PACKED", 35, 35, 3, tqfVar);
        b = ypfVar36;
        ypf ypfVar37 = new ypf("FLOAT_LIST_PACKED", 36, 36, 3, tqfVar2);
        ypf ypfVar38 = new ypf("INT64_LIST_PACKED", 37, 37, 3, tqfVar3);
        ypf ypfVar39 = new ypf("UINT64_LIST_PACKED", 38, 38, 3, tqfVar3);
        ypf ypfVar40 = new ypf("INT32_LIST_PACKED", 39, 39, 3, tqfVar4);
        ypf ypfVar41 = new ypf("FIXED64_LIST_PACKED", 40, 40, 3, tqfVar3);
        ypf ypfVar42 = new ypf("FIXED32_LIST_PACKED", 41, 41, 3, tqfVar4);
        ypf ypfVar43 = new ypf("BOOL_LIST_PACKED", 42, 42, 3, tqfVar5);
        ypf ypfVar44 = new ypf("UINT32_LIST_PACKED", 43, 43, 3, tqfVar4);
        ypf ypfVar45 = new ypf("ENUM_LIST_PACKED", 44, 44, 3, tqfVar9);
        ypf ypfVar46 = new ypf("SFIXED32_LIST_PACKED", 45, 45, 3, tqfVar4);
        ypf ypfVar47 = new ypf("SFIXED64_LIST_PACKED", 46, 46, 3, tqfVar3);
        ypf ypfVar48 = new ypf("SINT32_LIST_PACKED", 47, 47, 3, tqfVar4);
        ypf ypfVar49 = new ypf("SINT64_LIST_PACKED", 48, 48, 3, tqfVar3);
        c = ypfVar49;
        e = new ypf[]{ypfVar, ypfVar2, ypfVar3, ypfVar4, ypfVar5, ypfVar6, ypfVar7, ypfVar8, ypfVar9, ypfVar10, ypfVar11, ypfVar12, ypfVar13, ypfVar14, ypfVar15, ypfVar16, ypfVar17, ypfVar18, ypfVar19, ypfVar20, ypfVar21, ypfVar22, ypfVar23, ypfVar24, ypfVar25, ypfVar26, ypfVar27, ypfVar28, ypfVar29, ypfVar30, ypfVar31, ypfVar32, ypfVar33, ypfVar34, ypfVar35, ypfVar36, ypfVar37, ypfVar38, ypfVar39, ypfVar40, ypfVar41, ypfVar42, ypfVar43, ypfVar44, ypfVar45, ypfVar46, ypfVar47, ypfVar48, ypfVar49, new ypf("GROUP_LIST", 49, 49, 2, tqfVar7), new ypf("MAP", 50, 50, 4, tqf.VOID)};
        ypf[] values = values();
        d = new ypf[values.length];
        for (ypf ypfVar50 : values) {
            d[ypfVar50.a] = ypfVar50;
        }
    }

    public ypf(String str, int i, int i2, int i3, tqf tqfVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = tqfVar.a;
            }
        } else {
            Class cls2 = tqfVar.a;
        }
        if (i3 == 1) {
            tqf tqfVar2 = tqf.VOID;
            tqfVar.ordinal();
        }
    }

    public static ypf[] values() {
        return (ypf[]) e.clone();
    }
}
