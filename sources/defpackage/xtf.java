package defpackage;
public final class xtf {
    public static final xtf b;
    public static final xtf c;
    public static final xtf[] d;
    public static final xtf[] e;
    public final byte a;
    xtf EF0;

    static {
        suf sufVar = suf.DOUBLE;
        xtf xtfVar = new xtf("DOUBLE", 0, 0, 1, sufVar);
        suf sufVar2 = suf.FLOAT;
        xtf xtfVar2 = new xtf("FLOAT", 1, 1, 1, sufVar2);
        suf sufVar3 = suf.LONG;
        xtf xtfVar3 = new xtf("INT64", 2, 2, 1, sufVar3);
        xtf xtfVar4 = new xtf("UINT64", 3, 3, 1, sufVar3);
        suf sufVar4 = suf.INT;
        xtf xtfVar5 = new xtf("INT32", 4, 4, 1, sufVar4);
        xtf xtfVar6 = new xtf("FIXED64", 5, 5, 1, sufVar3);
        xtf xtfVar7 = new xtf("FIXED32", 6, 6, 1, sufVar4);
        suf sufVar5 = suf.BOOLEAN;
        xtf xtfVar8 = new xtf("BOOL", 7, 7, 1, sufVar5);
        suf sufVar6 = suf.STRING;
        xtf xtfVar9 = new xtf("STRING", 8, 8, 1, sufVar6);
        suf sufVar7 = suf.MESSAGE;
        xtf xtfVar10 = new xtf("MESSAGE", 9, 9, 1, sufVar7);
        suf sufVar8 = suf.BYTE_STRING;
        xtf xtfVar11 = new xtf("BYTES", 10, 10, 1, sufVar8);
        xtf xtfVar12 = new xtf("UINT32", 11, 11, 1, sufVar4);
        suf sufVar9 = suf.ENUM;
        xtf xtfVar13 = new xtf("ENUM", 12, 12, 1, sufVar9);
        xtf xtfVar14 = new xtf("SFIXED32", 13, 13, 1, sufVar4);
        xtf xtfVar15 = new xtf("SFIXED64", 14, 14, 1, sufVar3);
        xtf xtfVar16 = new xtf("SINT32", 15, 15, 1, sufVar4);
        xtf xtfVar17 = new xtf("SINT64", 16, 16, 1, sufVar3);
        xtf xtfVar18 = new xtf("GROUP", 17, 17, 1, sufVar7);
        xtf xtfVar19 = new xtf("DOUBLE_LIST", 18, 18, 2, sufVar);
        xtf xtfVar20 = new xtf("FLOAT_LIST", 19, 19, 2, sufVar2);
        xtf xtfVar21 = new xtf("INT64_LIST", 20, 20, 2, sufVar3);
        xtf xtfVar22 = new xtf("UINT64_LIST", 21, 21, 2, sufVar3);
        xtf xtfVar23 = new xtf("INT32_LIST", 22, 22, 2, sufVar4);
        xtf xtfVar24 = new xtf("FIXED64_LIST", 23, 23, 2, sufVar3);
        xtf xtfVar25 = new xtf("FIXED32_LIST", 24, 24, 2, sufVar4);
        xtf xtfVar26 = new xtf("BOOL_LIST", 25, 25, 2, sufVar5);
        xtf xtfVar27 = new xtf("STRING_LIST", 26, 26, 2, sufVar6);
        xtf xtfVar28 = new xtf("MESSAGE_LIST", 27, 27, 2, sufVar7);
        xtf xtfVar29 = new xtf("BYTES_LIST", 28, 28, 2, sufVar8);
        xtf xtfVar30 = new xtf("UINT32_LIST", 29, 29, 2, sufVar4);
        xtf xtfVar31 = new xtf("ENUM_LIST", 30, 30, 2, sufVar9);
        xtf xtfVar32 = new xtf("SFIXED32_LIST", 31, 31, 2, sufVar4);
        xtf xtfVar33 = new xtf("SFIXED64_LIST", 32, 32, 2, sufVar3);
        xtf xtfVar34 = new xtf("SINT32_LIST", 33, 33, 2, sufVar4);
        xtf xtfVar35 = new xtf("SINT64_LIST", 34, 34, 2, sufVar3);
        xtf xtfVar36 = new xtf("DOUBLE_LIST_PACKED", 35, 35, 3, sufVar);
        b = xtfVar36;
        xtf xtfVar37 = new xtf("FLOAT_LIST_PACKED", 36, 36, 3, sufVar2);
        xtf xtfVar38 = new xtf("INT64_LIST_PACKED", 37, 37, 3, sufVar3);
        xtf xtfVar39 = new xtf("UINT64_LIST_PACKED", 38, 38, 3, sufVar3);
        xtf xtfVar40 = new xtf("INT32_LIST_PACKED", 39, 39, 3, sufVar4);
        xtf xtfVar41 = new xtf("FIXED64_LIST_PACKED", 40, 40, 3, sufVar3);
        xtf xtfVar42 = new xtf("FIXED32_LIST_PACKED", 41, 41, 3, sufVar4);
        xtf xtfVar43 = new xtf("BOOL_LIST_PACKED", 42, 42, 3, sufVar5);
        xtf xtfVar44 = new xtf("UINT32_LIST_PACKED", 43, 43, 3, sufVar4);
        xtf xtfVar45 = new xtf("ENUM_LIST_PACKED", 44, 44, 3, sufVar9);
        xtf xtfVar46 = new xtf("SFIXED32_LIST_PACKED", 45, 45, 3, sufVar4);
        xtf xtfVar47 = new xtf("SFIXED64_LIST_PACKED", 46, 46, 3, sufVar3);
        xtf xtfVar48 = new xtf("SINT32_LIST_PACKED", 47, 47, 3, sufVar4);
        xtf xtfVar49 = new xtf("SINT64_LIST_PACKED", 48, 48, 3, sufVar3);
        c = xtfVar49;
        e = new xtf[]{xtfVar, xtfVar2, xtfVar3, xtfVar4, xtfVar5, xtfVar6, xtfVar7, xtfVar8, xtfVar9, xtfVar10, xtfVar11, xtfVar12, xtfVar13, xtfVar14, xtfVar15, xtfVar16, xtfVar17, xtfVar18, xtfVar19, xtfVar20, xtfVar21, xtfVar22, xtfVar23, xtfVar24, xtfVar25, xtfVar26, xtfVar27, xtfVar28, xtfVar29, xtfVar30, xtfVar31, xtfVar32, xtfVar33, xtfVar34, xtfVar35, xtfVar36, xtfVar37, xtfVar38, xtfVar39, xtfVar40, xtfVar41, xtfVar42, xtfVar43, xtfVar44, xtfVar45, xtfVar46, xtfVar47, xtfVar48, xtfVar49, new xtf("GROUP_LIST", 49, 49, 2, sufVar7), new xtf("MAP", 50, 50, 4, suf.VOID)};
        xtf[] values = values();
        d = new xtf[values.length];
        for (xtf xtfVar50 : values) {
            d[xtfVar50.a] = xtfVar50;
        }
    }

    public xtf(String str, int i, int i2, int i3, suf sufVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = sufVar.a;
            }
        } else {
            Class cls2 = sufVar.a;
        }
        if (i3 == 1) {
            suf sufVar2 = suf.VOID;
            sufVar.ordinal();
        }
    }

    public static xtf[] values() {
        return (xtf[]) e.clone();
    }
}
