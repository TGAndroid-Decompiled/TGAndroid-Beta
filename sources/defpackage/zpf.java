package defpackage;
public final class zpf {
    public static final zpf b;
    public static final zpf c;
    public static final zpf[] d;
    public static final zpf[] e;
    public final byte a;
    zpf EF0;

    static {
        uqf uqfVar = uqf.DOUBLE;
        zpf zpfVar = new zpf("DOUBLE", 0, 0, 1, uqfVar);
        uqf uqfVar2 = uqf.FLOAT;
        zpf zpfVar2 = new zpf("FLOAT", 1, 1, 1, uqfVar2);
        uqf uqfVar3 = uqf.LONG;
        zpf zpfVar3 = new zpf("INT64", 2, 2, 1, uqfVar3);
        zpf zpfVar4 = new zpf("UINT64", 3, 3, 1, uqfVar3);
        uqf uqfVar4 = uqf.INT;
        zpf zpfVar5 = new zpf("INT32", 4, 4, 1, uqfVar4);
        zpf zpfVar6 = new zpf("FIXED64", 5, 5, 1, uqfVar3);
        zpf zpfVar7 = new zpf("FIXED32", 6, 6, 1, uqfVar4);
        uqf uqfVar5 = uqf.BOOLEAN;
        zpf zpfVar8 = new zpf("BOOL", 7, 7, 1, uqfVar5);
        uqf uqfVar6 = uqf.STRING;
        zpf zpfVar9 = new zpf("STRING", 8, 8, 1, uqfVar6);
        uqf uqfVar7 = uqf.MESSAGE;
        zpf zpfVar10 = new zpf("MESSAGE", 9, 9, 1, uqfVar7);
        uqf uqfVar8 = uqf.BYTE_STRING;
        zpf zpfVar11 = new zpf("BYTES", 10, 10, 1, uqfVar8);
        zpf zpfVar12 = new zpf("UINT32", 11, 11, 1, uqfVar4);
        uqf uqfVar9 = uqf.ENUM;
        zpf zpfVar13 = new zpf("ENUM", 12, 12, 1, uqfVar9);
        zpf zpfVar14 = new zpf("SFIXED32", 13, 13, 1, uqfVar4);
        zpf zpfVar15 = new zpf("SFIXED64", 14, 14, 1, uqfVar3);
        zpf zpfVar16 = new zpf("SINT32", 15, 15, 1, uqfVar4);
        zpf zpfVar17 = new zpf("SINT64", 16, 16, 1, uqfVar3);
        zpf zpfVar18 = new zpf("GROUP", 17, 17, 1, uqfVar7);
        zpf zpfVar19 = new zpf("DOUBLE_LIST", 18, 18, 2, uqfVar);
        zpf zpfVar20 = new zpf("FLOAT_LIST", 19, 19, 2, uqfVar2);
        zpf zpfVar21 = new zpf("INT64_LIST", 20, 20, 2, uqfVar3);
        zpf zpfVar22 = new zpf("UINT64_LIST", 21, 21, 2, uqfVar3);
        zpf zpfVar23 = new zpf("INT32_LIST", 22, 22, 2, uqfVar4);
        zpf zpfVar24 = new zpf("FIXED64_LIST", 23, 23, 2, uqfVar3);
        zpf zpfVar25 = new zpf("FIXED32_LIST", 24, 24, 2, uqfVar4);
        zpf zpfVar26 = new zpf("BOOL_LIST", 25, 25, 2, uqfVar5);
        zpf zpfVar27 = new zpf("STRING_LIST", 26, 26, 2, uqfVar6);
        zpf zpfVar28 = new zpf("MESSAGE_LIST", 27, 27, 2, uqfVar7);
        zpf zpfVar29 = new zpf("BYTES_LIST", 28, 28, 2, uqfVar8);
        zpf zpfVar30 = new zpf("UINT32_LIST", 29, 29, 2, uqfVar4);
        zpf zpfVar31 = new zpf("ENUM_LIST", 30, 30, 2, uqfVar9);
        zpf zpfVar32 = new zpf("SFIXED32_LIST", 31, 31, 2, uqfVar4);
        zpf zpfVar33 = new zpf("SFIXED64_LIST", 32, 32, 2, uqfVar3);
        zpf zpfVar34 = new zpf("SINT32_LIST", 33, 33, 2, uqfVar4);
        zpf zpfVar35 = new zpf("SINT64_LIST", 34, 34, 2, uqfVar3);
        zpf zpfVar36 = new zpf("DOUBLE_LIST_PACKED", 35, 35, 3, uqfVar);
        b = zpfVar36;
        zpf zpfVar37 = new zpf("FLOAT_LIST_PACKED", 36, 36, 3, uqfVar2);
        zpf zpfVar38 = new zpf("INT64_LIST_PACKED", 37, 37, 3, uqfVar3);
        zpf zpfVar39 = new zpf("UINT64_LIST_PACKED", 38, 38, 3, uqfVar3);
        zpf zpfVar40 = new zpf("INT32_LIST_PACKED", 39, 39, 3, uqfVar4);
        zpf zpfVar41 = new zpf("FIXED64_LIST_PACKED", 40, 40, 3, uqfVar3);
        zpf zpfVar42 = new zpf("FIXED32_LIST_PACKED", 41, 41, 3, uqfVar4);
        zpf zpfVar43 = new zpf("BOOL_LIST_PACKED", 42, 42, 3, uqfVar5);
        zpf zpfVar44 = new zpf("UINT32_LIST_PACKED", 43, 43, 3, uqfVar4);
        zpf zpfVar45 = new zpf("ENUM_LIST_PACKED", 44, 44, 3, uqfVar9);
        zpf zpfVar46 = new zpf("SFIXED32_LIST_PACKED", 45, 45, 3, uqfVar4);
        zpf zpfVar47 = new zpf("SFIXED64_LIST_PACKED", 46, 46, 3, uqfVar3);
        zpf zpfVar48 = new zpf("SINT32_LIST_PACKED", 47, 47, 3, uqfVar4);
        zpf zpfVar49 = new zpf("SINT64_LIST_PACKED", 48, 48, 3, uqfVar3);
        c = zpfVar49;
        e = new zpf[]{zpfVar, zpfVar2, zpfVar3, zpfVar4, zpfVar5, zpfVar6, zpfVar7, zpfVar8, zpfVar9, zpfVar10, zpfVar11, zpfVar12, zpfVar13, zpfVar14, zpfVar15, zpfVar16, zpfVar17, zpfVar18, zpfVar19, zpfVar20, zpfVar21, zpfVar22, zpfVar23, zpfVar24, zpfVar25, zpfVar26, zpfVar27, zpfVar28, zpfVar29, zpfVar30, zpfVar31, zpfVar32, zpfVar33, zpfVar34, zpfVar35, zpfVar36, zpfVar37, zpfVar38, zpfVar39, zpfVar40, zpfVar41, zpfVar42, zpfVar43, zpfVar44, zpfVar45, zpfVar46, zpfVar47, zpfVar48, zpfVar49, new zpf("GROUP_LIST", 49, 49, 2, uqfVar7), new zpf("MAP", 50, 50, 4, uqf.VOID)};
        zpf[] values = values();
        d = new zpf[values.length];
        for (zpf zpfVar50 : values) {
            d[zpfVar50.a] = zpfVar50;
        }
    }

    public zpf(String str, int i, int i2, int i3, uqf uqfVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = uqfVar.a;
            }
        } else {
            Class cls2 = uqfVar.a;
        }
        if (i3 == 1) {
            uqf uqfVar2 = uqf.VOID;
            uqfVar.ordinal();
        }
    }

    public static zpf[] values() {
        return (zpf[]) e.clone();
    }
}
