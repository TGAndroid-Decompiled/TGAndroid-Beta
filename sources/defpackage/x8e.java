package defpackage;
public final class x8e {
    public static final x8e b;
    public static final x8e c;
    public static final x8e d;
    public static final x8e e;
    public static final x8e f;
    public static final x8e h;
    public static final x8e n;
    public static final x8e r;
    public static final x8e s;
    public static final x8e[] w;
    public static final x8e[] x;
    public final byte a;
    x8e EF0;

    static {
        pce pceVar = pce.DOUBLE;
        x8e x8eVar = new x8e("DOUBLE", 0, 0, 1, pceVar);
        pce pceVar2 = pce.FLOAT;
        x8e x8eVar2 = new x8e("FLOAT", 1, 1, 1, pceVar2);
        pce pceVar3 = pce.LONG;
        x8e x8eVar3 = new x8e("INT64", 2, 2, 1, pceVar3);
        x8e x8eVar4 = new x8e("UINT64", 3, 3, 1, pceVar3);
        pce pceVar4 = pce.INT;
        x8e x8eVar5 = new x8e("INT32", 4, 4, 1, pceVar4);
        x8e x8eVar6 = new x8e("FIXED64", 5, 5, 1, pceVar3);
        x8e x8eVar7 = new x8e("FIXED32", 6, 6, 1, pceVar4);
        pce pceVar5 = pce.BOOLEAN;
        x8e x8eVar8 = new x8e("BOOL", 7, 7, 1, pceVar5);
        pce pceVar6 = pce.STRING;
        x8e x8eVar9 = new x8e("STRING", 8, 8, 1, pceVar6);
        pce pceVar7 = pce.MESSAGE;
        x8e x8eVar10 = new x8e("MESSAGE", 9, 9, 1, pceVar7);
        b = x8eVar10;
        pce pceVar8 = pce.BYTE_STRING;
        x8e x8eVar11 = new x8e("BYTES", 10, 10, 1, pceVar8);
        x8e x8eVar12 = new x8e("UINT32", 11, 11, 1, pceVar4);
        pce pceVar9 = pce.ENUM;
        x8e x8eVar13 = new x8e("ENUM", 12, 12, 1, pceVar9);
        c = x8eVar13;
        x8e x8eVar14 = new x8e("SFIXED32", 13, 13, 1, pceVar4);
        x8e x8eVar15 = new x8e("SFIXED64", 14, 14, 1, pceVar3);
        x8e x8eVar16 = new x8e("SINT32", 15, 15, 1, pceVar4);
        x8e x8eVar17 = new x8e("SINT64", 16, 16, 1, pceVar3);
        x8e x8eVar18 = new x8e("GROUP", 17, 17, 1, pceVar7);
        d = x8eVar18;
        x8e x8eVar19 = new x8e("DOUBLE_LIST", 18, 18, 2, pceVar);
        e = x8eVar19;
        x8e x8eVar20 = new x8e("FLOAT_LIST", 19, 19, 2, pceVar2);
        x8e x8eVar21 = new x8e("INT64_LIST", 20, 20, 2, pceVar3);
        x8e x8eVar22 = new x8e("UINT64_LIST", 21, 21, 2, pceVar3);
        x8e x8eVar23 = new x8e("INT32_LIST", 22, 22, 2, pceVar4);
        x8e x8eVar24 = new x8e("FIXED64_LIST", 23, 23, 2, pceVar3);
        x8e x8eVar25 = new x8e("FIXED32_LIST", 24, 24, 2, pceVar4);
        x8e x8eVar26 = new x8e("BOOL_LIST", 25, 25, 2, pceVar5);
        x8e x8eVar27 = new x8e("STRING_LIST", 26, 26, 2, pceVar6);
        x8e x8eVar28 = new x8e("MESSAGE_LIST", 27, 27, 2, pceVar7);
        f = x8eVar28;
        x8e x8eVar29 = new x8e("BYTES_LIST", 28, 28, 2, pceVar8);
        x8e x8eVar30 = new x8e("UINT32_LIST", 29, 29, 2, pceVar4);
        x8e x8eVar31 = new x8e("ENUM_LIST", 30, 30, 2, pceVar9);
        h = x8eVar31;
        x8e x8eVar32 = new x8e("SFIXED32_LIST", 31, 31, 2, pceVar4);
        x8e x8eVar33 = new x8e("SFIXED64_LIST", 32, 32, 2, pceVar3);
        x8e x8eVar34 = new x8e("SINT32_LIST", 33, 33, 2, pceVar4);
        x8e x8eVar35 = new x8e("SINT64_LIST", 34, 34, 2, pceVar3);
        x8e x8eVar36 = new x8e("DOUBLE_LIST_PACKED", 35, 35, 3, pceVar);
        x8e x8eVar37 = new x8e("FLOAT_LIST_PACKED", 36, 36, 3, pceVar2);
        x8e x8eVar38 = new x8e("INT64_LIST_PACKED", 37, 37, 3, pceVar3);
        x8e x8eVar39 = new x8e("UINT64_LIST_PACKED", 38, 38, 3, pceVar3);
        x8e x8eVar40 = new x8e("INT32_LIST_PACKED", 39, 39, 3, pceVar4);
        x8e x8eVar41 = new x8e("FIXED64_LIST_PACKED", 40, 40, 3, pceVar3);
        x8e x8eVar42 = new x8e("FIXED32_LIST_PACKED", 41, 41, 3, pceVar4);
        x8e x8eVar43 = new x8e("BOOL_LIST_PACKED", 42, 42, 3, pceVar5);
        x8e x8eVar44 = new x8e("UINT32_LIST_PACKED", 43, 43, 3, pceVar4);
        x8e x8eVar45 = new x8e("ENUM_LIST_PACKED", 44, 44, 3, pceVar9);
        n = x8eVar45;
        x8e x8eVar46 = new x8e("SFIXED32_LIST_PACKED", 45, 45, 3, pceVar4);
        x8e x8eVar47 = new x8e("SFIXED64_LIST_PACKED", 46, 46, 3, pceVar3);
        x8e x8eVar48 = new x8e("SINT32_LIST_PACKED", 47, 47, 3, pceVar4);
        x8e x8eVar49 = new x8e("SINT64_LIST_PACKED", 48, 48, 3, pceVar3);
        x8e x8eVar50 = new x8e("GROUP_LIST", 49, 49, 2, pceVar7);
        r = x8eVar50;
        x8e x8eVar51 = new x8e("MAP", 50, 50, 4, pce.VOID);
        s = x8eVar51;
        x = new x8e[]{x8eVar, x8eVar2, x8eVar3, x8eVar4, x8eVar5, x8eVar6, x8eVar7, x8eVar8, x8eVar9, x8eVar10, x8eVar11, x8eVar12, x8eVar13, x8eVar14, x8eVar15, x8eVar16, x8eVar17, x8eVar18, x8eVar19, x8eVar20, x8eVar21, x8eVar22, x8eVar23, x8eVar24, x8eVar25, x8eVar26, x8eVar27, x8eVar28, x8eVar29, x8eVar30, x8eVar31, x8eVar32, x8eVar33, x8eVar34, x8eVar35, x8eVar36, x8eVar37, x8eVar38, x8eVar39, x8eVar40, x8eVar41, x8eVar42, x8eVar43, x8eVar44, x8eVar45, x8eVar46, x8eVar47, x8eVar48, x8eVar49, x8eVar50, x8eVar51};
        x8e[] values = values();
        w = new x8e[values.length];
        for (x8e x8eVar52 : values) {
            w[x8eVar52.a] = x8eVar52;
        }
    }

    public x8e(String str, int i, int i2, int i3, pce pceVar) {
        this.a = i2;
        int i4 = e9e.a[k09.F(i3)];
        if (i4 == 1 || i4 == 2) {
            Class cls = pceVar.a;
        }
        if (i3 == 1) {
            int i5 = e9e.b[pceVar.ordinal()];
        }
    }

    public static x8e[] values() {
        return (x8e[]) x.clone();
    }
}
