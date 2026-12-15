package defpackage;
public final class wwd {
    public static final wwd b;
    public static final wwd c;
    public static final wwd d;
    public static final wwd e;
    public static final wwd f;
    public static final wwd h;
    public static final wwd n;
    public static final wwd r;
    public static final wwd s;
    public static final wwd[] w;
    public static final wwd[] x;
    public final byte a;
    wwd EF0;

    static {
        o0e o0eVar = o0e.DOUBLE;
        wwd wwdVar = new wwd("DOUBLE", 0, 0, 1, o0eVar);
        o0e o0eVar2 = o0e.FLOAT;
        wwd wwdVar2 = new wwd("FLOAT", 1, 1, 1, o0eVar2);
        o0e o0eVar3 = o0e.LONG;
        wwd wwdVar3 = new wwd("INT64", 2, 2, 1, o0eVar3);
        wwd wwdVar4 = new wwd("UINT64", 3, 3, 1, o0eVar3);
        o0e o0eVar4 = o0e.INT;
        wwd wwdVar5 = new wwd("INT32", 4, 4, 1, o0eVar4);
        wwd wwdVar6 = new wwd("FIXED64", 5, 5, 1, o0eVar3);
        wwd wwdVar7 = new wwd("FIXED32", 6, 6, 1, o0eVar4);
        o0e o0eVar5 = o0e.BOOLEAN;
        wwd wwdVar8 = new wwd("BOOL", 7, 7, 1, o0eVar5);
        o0e o0eVar6 = o0e.STRING;
        wwd wwdVar9 = new wwd("STRING", 8, 8, 1, o0eVar6);
        o0e o0eVar7 = o0e.MESSAGE;
        wwd wwdVar10 = new wwd("MESSAGE", 9, 9, 1, o0eVar7);
        b = wwdVar10;
        o0e o0eVar8 = o0e.BYTE_STRING;
        wwd wwdVar11 = new wwd("BYTES", 10, 10, 1, o0eVar8);
        wwd wwdVar12 = new wwd("UINT32", 11, 11, 1, o0eVar4);
        o0e o0eVar9 = o0e.ENUM;
        wwd wwdVar13 = new wwd("ENUM", 12, 12, 1, o0eVar9);
        c = wwdVar13;
        wwd wwdVar14 = new wwd("SFIXED32", 13, 13, 1, o0eVar4);
        wwd wwdVar15 = new wwd("SFIXED64", 14, 14, 1, o0eVar3);
        wwd wwdVar16 = new wwd("SINT32", 15, 15, 1, o0eVar4);
        wwd wwdVar17 = new wwd("SINT64", 16, 16, 1, o0eVar3);
        wwd wwdVar18 = new wwd("GROUP", 17, 17, 1, o0eVar7);
        d = wwdVar18;
        wwd wwdVar19 = new wwd("DOUBLE_LIST", 18, 18, 2, o0eVar);
        e = wwdVar19;
        wwd wwdVar20 = new wwd("FLOAT_LIST", 19, 19, 2, o0eVar2);
        wwd wwdVar21 = new wwd("INT64_LIST", 20, 20, 2, o0eVar3);
        wwd wwdVar22 = new wwd("UINT64_LIST", 21, 21, 2, o0eVar3);
        wwd wwdVar23 = new wwd("INT32_LIST", 22, 22, 2, o0eVar4);
        wwd wwdVar24 = new wwd("FIXED64_LIST", 23, 23, 2, o0eVar3);
        wwd wwdVar25 = new wwd("FIXED32_LIST", 24, 24, 2, o0eVar4);
        wwd wwdVar26 = new wwd("BOOL_LIST", 25, 25, 2, o0eVar5);
        wwd wwdVar27 = new wwd("STRING_LIST", 26, 26, 2, o0eVar6);
        wwd wwdVar28 = new wwd("MESSAGE_LIST", 27, 27, 2, o0eVar7);
        f = wwdVar28;
        wwd wwdVar29 = new wwd("BYTES_LIST", 28, 28, 2, o0eVar8);
        wwd wwdVar30 = new wwd("UINT32_LIST", 29, 29, 2, o0eVar4);
        wwd wwdVar31 = new wwd("ENUM_LIST", 30, 30, 2, o0eVar9);
        h = wwdVar31;
        wwd wwdVar32 = new wwd("SFIXED32_LIST", 31, 31, 2, o0eVar4);
        wwd wwdVar33 = new wwd("SFIXED64_LIST", 32, 32, 2, o0eVar3);
        wwd wwdVar34 = new wwd("SINT32_LIST", 33, 33, 2, o0eVar4);
        wwd wwdVar35 = new wwd("SINT64_LIST", 34, 34, 2, o0eVar3);
        wwd wwdVar36 = new wwd("DOUBLE_LIST_PACKED", 35, 35, 3, o0eVar);
        wwd wwdVar37 = new wwd("FLOAT_LIST_PACKED", 36, 36, 3, o0eVar2);
        wwd wwdVar38 = new wwd("INT64_LIST_PACKED", 37, 37, 3, o0eVar3);
        wwd wwdVar39 = new wwd("UINT64_LIST_PACKED", 38, 38, 3, o0eVar3);
        wwd wwdVar40 = new wwd("INT32_LIST_PACKED", 39, 39, 3, o0eVar4);
        wwd wwdVar41 = new wwd("FIXED64_LIST_PACKED", 40, 40, 3, o0eVar3);
        wwd wwdVar42 = new wwd("FIXED32_LIST_PACKED", 41, 41, 3, o0eVar4);
        wwd wwdVar43 = new wwd("BOOL_LIST_PACKED", 42, 42, 3, o0eVar5);
        wwd wwdVar44 = new wwd("UINT32_LIST_PACKED", 43, 43, 3, o0eVar4);
        wwd wwdVar45 = new wwd("ENUM_LIST_PACKED", 44, 44, 3, o0eVar9);
        n = wwdVar45;
        wwd wwdVar46 = new wwd("SFIXED32_LIST_PACKED", 45, 45, 3, o0eVar4);
        wwd wwdVar47 = new wwd("SFIXED64_LIST_PACKED", 46, 46, 3, o0eVar3);
        wwd wwdVar48 = new wwd("SINT32_LIST_PACKED", 47, 47, 3, o0eVar4);
        wwd wwdVar49 = new wwd("SINT64_LIST_PACKED", 48, 48, 3, o0eVar3);
        wwd wwdVar50 = new wwd("GROUP_LIST", 49, 49, 2, o0eVar7);
        r = wwdVar50;
        wwd wwdVar51 = new wwd("MAP", 50, 50, 4, o0e.VOID);
        s = wwdVar51;
        x = new wwd[]{wwdVar, wwdVar2, wwdVar3, wwdVar4, wwdVar5, wwdVar6, wwdVar7, wwdVar8, wwdVar9, wwdVar10, wwdVar11, wwdVar12, wwdVar13, wwdVar14, wwdVar15, wwdVar16, wwdVar17, wwdVar18, wwdVar19, wwdVar20, wwdVar21, wwdVar22, wwdVar23, wwdVar24, wwdVar25, wwdVar26, wwdVar27, wwdVar28, wwdVar29, wwdVar30, wwdVar31, wwdVar32, wwdVar33, wwdVar34, wwdVar35, wwdVar36, wwdVar37, wwdVar38, wwdVar39, wwdVar40, wwdVar41, wwdVar42, wwdVar43, wwdVar44, wwdVar45, wwdVar46, wwdVar47, wwdVar48, wwdVar49, wwdVar50, wwdVar51};
        wwd[] values = values();
        w = new wwd[values.length];
        for (wwd wwdVar52 : values) {
            w[wwdVar52.a] = wwdVar52;
        }
    }

    public wwd(String str, int i, int i2, int i3, o0e o0eVar) {
        this.a = i2;
        int i4 = dxd.a[zs8.F(i3)];
        if (i4 == 1 || i4 == 2) {
            Class cls = o0eVar.a;
        }
        if (i3 == 1) {
            int i5 = dxd.b[o0eVar.ordinal()];
        }
    }

    public static wwd[] values() {
        return (wwd[]) x.clone();
    }
}
