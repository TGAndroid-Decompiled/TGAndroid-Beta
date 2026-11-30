package defpackage;
public final class wnf {
    public static final wnf b;
    public static final wnf c;
    public static final wnf[] d;
    public static final wnf[] e;
    public final byte a;
    wnf EF0;

    static {
        rof rofVar = rof.DOUBLE;
        wnf wnfVar = new wnf("DOUBLE", 0, 0, 1, rofVar);
        rof rofVar2 = rof.FLOAT;
        wnf wnfVar2 = new wnf("FLOAT", 1, 1, 1, rofVar2);
        rof rofVar3 = rof.LONG;
        wnf wnfVar3 = new wnf("INT64", 2, 2, 1, rofVar3);
        wnf wnfVar4 = new wnf("UINT64", 3, 3, 1, rofVar3);
        rof rofVar4 = rof.INT;
        wnf wnfVar5 = new wnf("INT32", 4, 4, 1, rofVar4);
        wnf wnfVar6 = new wnf("FIXED64", 5, 5, 1, rofVar3);
        wnf wnfVar7 = new wnf("FIXED32", 6, 6, 1, rofVar4);
        rof rofVar5 = rof.BOOLEAN;
        wnf wnfVar8 = new wnf("BOOL", 7, 7, 1, rofVar5);
        rof rofVar6 = rof.STRING;
        wnf wnfVar9 = new wnf("STRING", 8, 8, 1, rofVar6);
        rof rofVar7 = rof.MESSAGE;
        wnf wnfVar10 = new wnf("MESSAGE", 9, 9, 1, rofVar7);
        rof rofVar8 = rof.BYTE_STRING;
        wnf wnfVar11 = new wnf("BYTES", 10, 10, 1, rofVar8);
        wnf wnfVar12 = new wnf("UINT32", 11, 11, 1, rofVar4);
        rof rofVar9 = rof.ENUM;
        wnf wnfVar13 = new wnf("ENUM", 12, 12, 1, rofVar9);
        wnf wnfVar14 = new wnf("SFIXED32", 13, 13, 1, rofVar4);
        wnf wnfVar15 = new wnf("SFIXED64", 14, 14, 1, rofVar3);
        wnf wnfVar16 = new wnf("SINT32", 15, 15, 1, rofVar4);
        wnf wnfVar17 = new wnf("SINT64", 16, 16, 1, rofVar3);
        wnf wnfVar18 = new wnf("GROUP", 17, 17, 1, rofVar7);
        wnf wnfVar19 = new wnf("DOUBLE_LIST", 18, 18, 2, rofVar);
        wnf wnfVar20 = new wnf("FLOAT_LIST", 19, 19, 2, rofVar2);
        wnf wnfVar21 = new wnf("INT64_LIST", 20, 20, 2, rofVar3);
        wnf wnfVar22 = new wnf("UINT64_LIST", 21, 21, 2, rofVar3);
        wnf wnfVar23 = new wnf("INT32_LIST", 22, 22, 2, rofVar4);
        wnf wnfVar24 = new wnf("FIXED64_LIST", 23, 23, 2, rofVar3);
        wnf wnfVar25 = new wnf("FIXED32_LIST", 24, 24, 2, rofVar4);
        wnf wnfVar26 = new wnf("BOOL_LIST", 25, 25, 2, rofVar5);
        wnf wnfVar27 = new wnf("STRING_LIST", 26, 26, 2, rofVar6);
        wnf wnfVar28 = new wnf("MESSAGE_LIST", 27, 27, 2, rofVar7);
        wnf wnfVar29 = new wnf("BYTES_LIST", 28, 28, 2, rofVar8);
        wnf wnfVar30 = new wnf("UINT32_LIST", 29, 29, 2, rofVar4);
        wnf wnfVar31 = new wnf("ENUM_LIST", 30, 30, 2, rofVar9);
        wnf wnfVar32 = new wnf("SFIXED32_LIST", 31, 31, 2, rofVar4);
        wnf wnfVar33 = new wnf("SFIXED64_LIST", 32, 32, 2, rofVar3);
        wnf wnfVar34 = new wnf("SINT32_LIST", 33, 33, 2, rofVar4);
        wnf wnfVar35 = new wnf("SINT64_LIST", 34, 34, 2, rofVar3);
        wnf wnfVar36 = new wnf("DOUBLE_LIST_PACKED", 35, 35, 3, rofVar);
        b = wnfVar36;
        wnf wnfVar37 = new wnf("FLOAT_LIST_PACKED", 36, 36, 3, rofVar2);
        wnf wnfVar38 = new wnf("INT64_LIST_PACKED", 37, 37, 3, rofVar3);
        wnf wnfVar39 = new wnf("UINT64_LIST_PACKED", 38, 38, 3, rofVar3);
        wnf wnfVar40 = new wnf("INT32_LIST_PACKED", 39, 39, 3, rofVar4);
        wnf wnfVar41 = new wnf("FIXED64_LIST_PACKED", 40, 40, 3, rofVar3);
        wnf wnfVar42 = new wnf("FIXED32_LIST_PACKED", 41, 41, 3, rofVar4);
        wnf wnfVar43 = new wnf("BOOL_LIST_PACKED", 42, 42, 3, rofVar5);
        wnf wnfVar44 = new wnf("UINT32_LIST_PACKED", 43, 43, 3, rofVar4);
        wnf wnfVar45 = new wnf("ENUM_LIST_PACKED", 44, 44, 3, rofVar9);
        wnf wnfVar46 = new wnf("SFIXED32_LIST_PACKED", 45, 45, 3, rofVar4);
        wnf wnfVar47 = new wnf("SFIXED64_LIST_PACKED", 46, 46, 3, rofVar3);
        wnf wnfVar48 = new wnf("SINT32_LIST_PACKED", 47, 47, 3, rofVar4);
        wnf wnfVar49 = new wnf("SINT64_LIST_PACKED", 48, 48, 3, rofVar3);
        c = wnfVar49;
        e = new wnf[]{wnfVar, wnfVar2, wnfVar3, wnfVar4, wnfVar5, wnfVar6, wnfVar7, wnfVar8, wnfVar9, wnfVar10, wnfVar11, wnfVar12, wnfVar13, wnfVar14, wnfVar15, wnfVar16, wnfVar17, wnfVar18, wnfVar19, wnfVar20, wnfVar21, wnfVar22, wnfVar23, wnfVar24, wnfVar25, wnfVar26, wnfVar27, wnfVar28, wnfVar29, wnfVar30, wnfVar31, wnfVar32, wnfVar33, wnfVar34, wnfVar35, wnfVar36, wnfVar37, wnfVar38, wnfVar39, wnfVar40, wnfVar41, wnfVar42, wnfVar43, wnfVar44, wnfVar45, wnfVar46, wnfVar47, wnfVar48, wnfVar49, new wnf("GROUP_LIST", 49, 49, 2, rofVar7), new wnf("MAP", 50, 50, 4, rof.VOID)};
        wnf[] values = values();
        d = new wnf[values.length];
        for (wnf wnfVar50 : values) {
            d[wnfVar50.a] = wnfVar50;
        }
    }

    public wnf(String str, int i, int i2, int i3, rof rofVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = rofVar.a;
            }
        } else {
            Class cls2 = rofVar.a;
        }
        if (i3 == 1) {
            rof rofVar2 = rof.VOID;
            rofVar.ordinal();
        }
    }

    public static wnf[] values() {
        return (wnf[]) e.clone();
    }
}
