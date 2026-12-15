package defpackage;
public final class wee {
    public static final wee b;
    public static final wee c;
    public static final wee[] d;
    public static final wee[] e;
    public final byte a;
    wee EF0;

    static {
        sje sjeVar = sje.DOUBLE;
        wee weeVar = new wee("DOUBLE", 0, 0, 1, sjeVar);
        sje sjeVar2 = sje.FLOAT;
        wee weeVar2 = new wee("FLOAT", 1, 1, 1, sjeVar2);
        sje sjeVar3 = sje.LONG;
        wee weeVar3 = new wee("INT64", 2, 2, 1, sjeVar3);
        wee weeVar4 = new wee("UINT64", 3, 3, 1, sjeVar3);
        sje sjeVar4 = sje.INT;
        wee weeVar5 = new wee("INT32", 4, 4, 1, sjeVar4);
        wee weeVar6 = new wee("FIXED64", 5, 5, 1, sjeVar3);
        wee weeVar7 = new wee("FIXED32", 6, 6, 1, sjeVar4);
        sje sjeVar5 = sje.BOOLEAN;
        wee weeVar8 = new wee("BOOL", 7, 7, 1, sjeVar5);
        sje sjeVar6 = sje.STRING;
        wee weeVar9 = new wee("STRING", 8, 8, 1, sjeVar6);
        sje sjeVar7 = sje.MESSAGE;
        wee weeVar10 = new wee("MESSAGE", 9, 9, 1, sjeVar7);
        sje sjeVar8 = sje.BYTE_STRING;
        wee weeVar11 = new wee("BYTES", 10, 10, 1, sjeVar8);
        wee weeVar12 = new wee("UINT32", 11, 11, 1, sjeVar4);
        sje sjeVar9 = sje.ENUM;
        wee weeVar13 = new wee("ENUM", 12, 12, 1, sjeVar9);
        wee weeVar14 = new wee("SFIXED32", 13, 13, 1, sjeVar4);
        wee weeVar15 = new wee("SFIXED64", 14, 14, 1, sjeVar3);
        wee weeVar16 = new wee("SINT32", 15, 15, 1, sjeVar4);
        wee weeVar17 = new wee("SINT64", 16, 16, 1, sjeVar3);
        wee weeVar18 = new wee("GROUP", 17, 17, 1, sjeVar7);
        wee weeVar19 = new wee("DOUBLE_LIST", 18, 18, 2, sjeVar);
        wee weeVar20 = new wee("FLOAT_LIST", 19, 19, 2, sjeVar2);
        wee weeVar21 = new wee("INT64_LIST", 20, 20, 2, sjeVar3);
        wee weeVar22 = new wee("UINT64_LIST", 21, 21, 2, sjeVar3);
        wee weeVar23 = new wee("INT32_LIST", 22, 22, 2, sjeVar4);
        wee weeVar24 = new wee("FIXED64_LIST", 23, 23, 2, sjeVar3);
        wee weeVar25 = new wee("FIXED32_LIST", 24, 24, 2, sjeVar4);
        wee weeVar26 = new wee("BOOL_LIST", 25, 25, 2, sjeVar5);
        wee weeVar27 = new wee("STRING_LIST", 26, 26, 2, sjeVar6);
        wee weeVar28 = new wee("MESSAGE_LIST", 27, 27, 2, sjeVar7);
        wee weeVar29 = new wee("BYTES_LIST", 28, 28, 2, sjeVar8);
        wee weeVar30 = new wee("UINT32_LIST", 29, 29, 2, sjeVar4);
        wee weeVar31 = new wee("ENUM_LIST", 30, 30, 2, sjeVar9);
        wee weeVar32 = new wee("SFIXED32_LIST", 31, 31, 2, sjeVar4);
        wee weeVar33 = new wee("SFIXED64_LIST", 32, 32, 2, sjeVar3);
        wee weeVar34 = new wee("SINT32_LIST", 33, 33, 2, sjeVar4);
        wee weeVar35 = new wee("SINT64_LIST", 34, 34, 2, sjeVar3);
        wee weeVar36 = new wee("DOUBLE_LIST_PACKED", 35, 35, 3, sjeVar);
        b = weeVar36;
        wee weeVar37 = new wee("FLOAT_LIST_PACKED", 36, 36, 3, sjeVar2);
        wee weeVar38 = new wee("INT64_LIST_PACKED", 37, 37, 3, sjeVar3);
        wee weeVar39 = new wee("UINT64_LIST_PACKED", 38, 38, 3, sjeVar3);
        wee weeVar40 = new wee("INT32_LIST_PACKED", 39, 39, 3, sjeVar4);
        wee weeVar41 = new wee("FIXED64_LIST_PACKED", 40, 40, 3, sjeVar3);
        wee weeVar42 = new wee("FIXED32_LIST_PACKED", 41, 41, 3, sjeVar4);
        wee weeVar43 = new wee("BOOL_LIST_PACKED", 42, 42, 3, sjeVar5);
        wee weeVar44 = new wee("UINT32_LIST_PACKED", 43, 43, 3, sjeVar4);
        wee weeVar45 = new wee("ENUM_LIST_PACKED", 44, 44, 3, sjeVar9);
        wee weeVar46 = new wee("SFIXED32_LIST_PACKED", 45, 45, 3, sjeVar4);
        wee weeVar47 = new wee("SFIXED64_LIST_PACKED", 46, 46, 3, sjeVar3);
        wee weeVar48 = new wee("SINT32_LIST_PACKED", 47, 47, 3, sjeVar4);
        wee weeVar49 = new wee("SINT64_LIST_PACKED", 48, 48, 3, sjeVar3);
        c = weeVar49;
        e = new wee[]{weeVar, weeVar2, weeVar3, weeVar4, weeVar5, weeVar6, weeVar7, weeVar8, weeVar9, weeVar10, weeVar11, weeVar12, weeVar13, weeVar14, weeVar15, weeVar16, weeVar17, weeVar18, weeVar19, weeVar20, weeVar21, weeVar22, weeVar23, weeVar24, weeVar25, weeVar26, weeVar27, weeVar28, weeVar29, weeVar30, weeVar31, weeVar32, weeVar33, weeVar34, weeVar35, weeVar36, weeVar37, weeVar38, weeVar39, weeVar40, weeVar41, weeVar42, weeVar43, weeVar44, weeVar45, weeVar46, weeVar47, weeVar48, weeVar49, new wee("GROUP_LIST", 49, 49, 2, sjeVar7), new wee("MAP", 50, 50, 4, sje.VOID)};
        wee[] values = values();
        d = new wee[values.length];
        for (wee weeVar50 : values) {
            d[weeVar50.a] = weeVar50;
        }
    }

    public wee(String str, int i, int i2, int i3, sje sjeVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = sjeVar.a;
            }
        } else {
            Class cls2 = sjeVar.a;
        }
        if (i3 == 1) {
            sje sjeVar2 = sje.VOID;
            sjeVar.ordinal();
        }
    }

    public static wee[] values() {
        return (wee[]) e.clone();
    }
}
