package defpackage;
public final class wri {
    public static final wri b;
    public static final wri c;
    public static final wri[] d;
    public static final wri[] e;
    public final byte a;
    wri EF0;

    static {
        rsi rsiVar = rsi.DOUBLE;
        wri wriVar = new wri("DOUBLE", 0, 0, 1, rsiVar);
        rsi rsiVar2 = rsi.FLOAT;
        wri wriVar2 = new wri("FLOAT", 1, 1, 1, rsiVar2);
        rsi rsiVar3 = rsi.LONG;
        wri wriVar3 = new wri("INT64", 2, 2, 1, rsiVar3);
        wri wriVar4 = new wri("UINT64", 3, 3, 1, rsiVar3);
        rsi rsiVar4 = rsi.INT;
        wri wriVar5 = new wri("INT32", 4, 4, 1, rsiVar4);
        wri wriVar6 = new wri("FIXED64", 5, 5, 1, rsiVar3);
        wri wriVar7 = new wri("FIXED32", 6, 6, 1, rsiVar4);
        rsi rsiVar5 = rsi.BOOLEAN;
        wri wriVar8 = new wri("BOOL", 7, 7, 1, rsiVar5);
        rsi rsiVar6 = rsi.STRING;
        wri wriVar9 = new wri("STRING", 8, 8, 1, rsiVar6);
        rsi rsiVar7 = rsi.MESSAGE;
        wri wriVar10 = new wri("MESSAGE", 9, 9, 1, rsiVar7);
        rsi rsiVar8 = rsi.BYTE_STRING;
        wri wriVar11 = new wri("BYTES", 10, 10, 1, rsiVar8);
        wri wriVar12 = new wri("UINT32", 11, 11, 1, rsiVar4);
        rsi rsiVar9 = rsi.ENUM;
        wri wriVar13 = new wri("ENUM", 12, 12, 1, rsiVar9);
        wri wriVar14 = new wri("SFIXED32", 13, 13, 1, rsiVar4);
        wri wriVar15 = new wri("SFIXED64", 14, 14, 1, rsiVar3);
        wri wriVar16 = new wri("SINT32", 15, 15, 1, rsiVar4);
        wri wriVar17 = new wri("SINT64", 16, 16, 1, rsiVar3);
        wri wriVar18 = new wri("GROUP", 17, 17, 1, rsiVar7);
        wri wriVar19 = new wri("DOUBLE_LIST", 18, 18, 2, rsiVar);
        wri wriVar20 = new wri("FLOAT_LIST", 19, 19, 2, rsiVar2);
        wri wriVar21 = new wri("INT64_LIST", 20, 20, 2, rsiVar3);
        wri wriVar22 = new wri("UINT64_LIST", 21, 21, 2, rsiVar3);
        wri wriVar23 = new wri("INT32_LIST", 22, 22, 2, rsiVar4);
        wri wriVar24 = new wri("FIXED64_LIST", 23, 23, 2, rsiVar3);
        wri wriVar25 = new wri("FIXED32_LIST", 24, 24, 2, rsiVar4);
        wri wriVar26 = new wri("BOOL_LIST", 25, 25, 2, rsiVar5);
        wri wriVar27 = new wri("STRING_LIST", 26, 26, 2, rsiVar6);
        wri wriVar28 = new wri("MESSAGE_LIST", 27, 27, 2, rsiVar7);
        wri wriVar29 = new wri("BYTES_LIST", 28, 28, 2, rsiVar8);
        wri wriVar30 = new wri("UINT32_LIST", 29, 29, 2, rsiVar4);
        wri wriVar31 = new wri("ENUM_LIST", 30, 30, 2, rsiVar9);
        wri wriVar32 = new wri("SFIXED32_LIST", 31, 31, 2, rsiVar4);
        wri wriVar33 = new wri("SFIXED64_LIST", 32, 32, 2, rsiVar3);
        wri wriVar34 = new wri("SINT32_LIST", 33, 33, 2, rsiVar4);
        wri wriVar35 = new wri("SINT64_LIST", 34, 34, 2, rsiVar3);
        wri wriVar36 = new wri("DOUBLE_LIST_PACKED", 35, 35, 3, rsiVar);
        b = wriVar36;
        wri wriVar37 = new wri("FLOAT_LIST_PACKED", 36, 36, 3, rsiVar2);
        wri wriVar38 = new wri("INT64_LIST_PACKED", 37, 37, 3, rsiVar3);
        wri wriVar39 = new wri("UINT64_LIST_PACKED", 38, 38, 3, rsiVar3);
        wri wriVar40 = new wri("INT32_LIST_PACKED", 39, 39, 3, rsiVar4);
        wri wriVar41 = new wri("FIXED64_LIST_PACKED", 40, 40, 3, rsiVar3);
        wri wriVar42 = new wri("FIXED32_LIST_PACKED", 41, 41, 3, rsiVar4);
        wri wriVar43 = new wri("BOOL_LIST_PACKED", 42, 42, 3, rsiVar5);
        wri wriVar44 = new wri("UINT32_LIST_PACKED", 43, 43, 3, rsiVar4);
        wri wriVar45 = new wri("ENUM_LIST_PACKED", 44, 44, 3, rsiVar9);
        wri wriVar46 = new wri("SFIXED32_LIST_PACKED", 45, 45, 3, rsiVar4);
        wri wriVar47 = new wri("SFIXED64_LIST_PACKED", 46, 46, 3, rsiVar3);
        wri wriVar48 = new wri("SINT32_LIST_PACKED", 47, 47, 3, rsiVar4);
        wri wriVar49 = new wri("SINT64_LIST_PACKED", 48, 48, 3, rsiVar3);
        c = wriVar49;
        e = new wri[]{wriVar, wriVar2, wriVar3, wriVar4, wriVar5, wriVar6, wriVar7, wriVar8, wriVar9, wriVar10, wriVar11, wriVar12, wriVar13, wriVar14, wriVar15, wriVar16, wriVar17, wriVar18, wriVar19, wriVar20, wriVar21, wriVar22, wriVar23, wriVar24, wriVar25, wriVar26, wriVar27, wriVar28, wriVar29, wriVar30, wriVar31, wriVar32, wriVar33, wriVar34, wriVar35, wriVar36, wriVar37, wriVar38, wriVar39, wriVar40, wriVar41, wriVar42, wriVar43, wriVar44, wriVar45, wriVar46, wriVar47, wriVar48, wriVar49, new wri("GROUP_LIST", 49, 49, 2, rsiVar7), new wri("MAP", 50, 50, 4, rsi.VOID)};
        wri[] values = values();
        d = new wri[values.length];
        for (wri wriVar50 : values) {
            d[wriVar50.a] = wriVar50;
        }
    }

    public wri(String str, int i, int i2, int i3, rsi rsiVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = rsiVar.a;
            }
        } else {
            Class cls2 = rsiVar.a;
        }
        if (i3 == 1) {
            rsi rsiVar2 = rsi.VOID;
            rsiVar.ordinal();
        }
    }

    public static wri[] values() {
        return (wri[]) e.clone();
    }
}
