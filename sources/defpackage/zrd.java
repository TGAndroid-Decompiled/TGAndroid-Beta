package defpackage;
public final class zrd {
    public static final zrd b;
    public static final zrd c;
    public static final zrd d;
    public static final zrd e;
    public static final zrd f;
    public static final zrd h;
    public static final zrd n;
    public static final zrd r;
    public static final zrd s;
    public static final zrd[] w;
    public static final zrd[] x;
    public final byte a;
    zrd EF0;

    static {
        rvd rvdVar = rvd.DOUBLE;
        zrd zrdVar = new zrd("DOUBLE", 0, 0, 1, rvdVar);
        rvd rvdVar2 = rvd.FLOAT;
        zrd zrdVar2 = new zrd("FLOAT", 1, 1, 1, rvdVar2);
        rvd rvdVar3 = rvd.LONG;
        zrd zrdVar3 = new zrd("INT64", 2, 2, 1, rvdVar3);
        zrd zrdVar4 = new zrd("UINT64", 3, 3, 1, rvdVar3);
        rvd rvdVar4 = rvd.INT;
        zrd zrdVar5 = new zrd("INT32", 4, 4, 1, rvdVar4);
        zrd zrdVar6 = new zrd("FIXED64", 5, 5, 1, rvdVar3);
        zrd zrdVar7 = new zrd("FIXED32", 6, 6, 1, rvdVar4);
        rvd rvdVar5 = rvd.BOOLEAN;
        zrd zrdVar8 = new zrd("BOOL", 7, 7, 1, rvdVar5);
        rvd rvdVar6 = rvd.STRING;
        zrd zrdVar9 = new zrd("STRING", 8, 8, 1, rvdVar6);
        rvd rvdVar7 = rvd.MESSAGE;
        zrd zrdVar10 = new zrd("MESSAGE", 9, 9, 1, rvdVar7);
        b = zrdVar10;
        rvd rvdVar8 = rvd.BYTE_STRING;
        zrd zrdVar11 = new zrd("BYTES", 10, 10, 1, rvdVar8);
        zrd zrdVar12 = new zrd("UINT32", 11, 11, 1, rvdVar4);
        rvd rvdVar9 = rvd.ENUM;
        zrd zrdVar13 = new zrd("ENUM", 12, 12, 1, rvdVar9);
        c = zrdVar13;
        zrd zrdVar14 = new zrd("SFIXED32", 13, 13, 1, rvdVar4);
        zrd zrdVar15 = new zrd("SFIXED64", 14, 14, 1, rvdVar3);
        zrd zrdVar16 = new zrd("SINT32", 15, 15, 1, rvdVar4);
        zrd zrdVar17 = new zrd("SINT64", 16, 16, 1, rvdVar3);
        zrd zrdVar18 = new zrd("GROUP", 17, 17, 1, rvdVar7);
        d = zrdVar18;
        zrd zrdVar19 = new zrd("DOUBLE_LIST", 18, 18, 2, rvdVar);
        e = zrdVar19;
        zrd zrdVar20 = new zrd("FLOAT_LIST", 19, 19, 2, rvdVar2);
        zrd zrdVar21 = new zrd("INT64_LIST", 20, 20, 2, rvdVar3);
        zrd zrdVar22 = new zrd("UINT64_LIST", 21, 21, 2, rvdVar3);
        zrd zrdVar23 = new zrd("INT32_LIST", 22, 22, 2, rvdVar4);
        zrd zrdVar24 = new zrd("FIXED64_LIST", 23, 23, 2, rvdVar3);
        zrd zrdVar25 = new zrd("FIXED32_LIST", 24, 24, 2, rvdVar4);
        zrd zrdVar26 = new zrd("BOOL_LIST", 25, 25, 2, rvdVar5);
        zrd zrdVar27 = new zrd("STRING_LIST", 26, 26, 2, rvdVar6);
        zrd zrdVar28 = new zrd("MESSAGE_LIST", 27, 27, 2, rvdVar7);
        f = zrdVar28;
        zrd zrdVar29 = new zrd("BYTES_LIST", 28, 28, 2, rvdVar8);
        zrd zrdVar30 = new zrd("UINT32_LIST", 29, 29, 2, rvdVar4);
        zrd zrdVar31 = new zrd("ENUM_LIST", 30, 30, 2, rvdVar9);
        h = zrdVar31;
        zrd zrdVar32 = new zrd("SFIXED32_LIST", 31, 31, 2, rvdVar4);
        zrd zrdVar33 = new zrd("SFIXED64_LIST", 32, 32, 2, rvdVar3);
        zrd zrdVar34 = new zrd("SINT32_LIST", 33, 33, 2, rvdVar4);
        zrd zrdVar35 = new zrd("SINT64_LIST", 34, 34, 2, rvdVar3);
        zrd zrdVar36 = new zrd("DOUBLE_LIST_PACKED", 35, 35, 3, rvdVar);
        zrd zrdVar37 = new zrd("FLOAT_LIST_PACKED", 36, 36, 3, rvdVar2);
        zrd zrdVar38 = new zrd("INT64_LIST_PACKED", 37, 37, 3, rvdVar3);
        zrd zrdVar39 = new zrd("UINT64_LIST_PACKED", 38, 38, 3, rvdVar3);
        zrd zrdVar40 = new zrd("INT32_LIST_PACKED", 39, 39, 3, rvdVar4);
        zrd zrdVar41 = new zrd("FIXED64_LIST_PACKED", 40, 40, 3, rvdVar3);
        zrd zrdVar42 = new zrd("FIXED32_LIST_PACKED", 41, 41, 3, rvdVar4);
        zrd zrdVar43 = new zrd("BOOL_LIST_PACKED", 42, 42, 3, rvdVar5);
        zrd zrdVar44 = new zrd("UINT32_LIST_PACKED", 43, 43, 3, rvdVar4);
        zrd zrdVar45 = new zrd("ENUM_LIST_PACKED", 44, 44, 3, rvdVar9);
        n = zrdVar45;
        zrd zrdVar46 = new zrd("SFIXED32_LIST_PACKED", 45, 45, 3, rvdVar4);
        zrd zrdVar47 = new zrd("SFIXED64_LIST_PACKED", 46, 46, 3, rvdVar3);
        zrd zrdVar48 = new zrd("SINT32_LIST_PACKED", 47, 47, 3, rvdVar4);
        zrd zrdVar49 = new zrd("SINT64_LIST_PACKED", 48, 48, 3, rvdVar3);
        zrd zrdVar50 = new zrd("GROUP_LIST", 49, 49, 2, rvdVar7);
        r = zrdVar50;
        zrd zrdVar51 = new zrd("MAP", 50, 50, 4, rvd.VOID);
        s = zrdVar51;
        x = new zrd[]{zrdVar, zrdVar2, zrdVar3, zrdVar4, zrdVar5, zrdVar6, zrdVar7, zrdVar8, zrdVar9, zrdVar10, zrdVar11, zrdVar12, zrdVar13, zrdVar14, zrdVar15, zrdVar16, zrdVar17, zrdVar18, zrdVar19, zrdVar20, zrdVar21, zrdVar22, zrdVar23, zrdVar24, zrdVar25, zrdVar26, zrdVar27, zrdVar28, zrdVar29, zrdVar30, zrdVar31, zrdVar32, zrdVar33, zrdVar34, zrdVar35, zrdVar36, zrdVar37, zrdVar38, zrdVar39, zrdVar40, zrdVar41, zrdVar42, zrdVar43, zrdVar44, zrdVar45, zrdVar46, zrdVar47, zrdVar48, zrdVar49, zrdVar50, zrdVar51};
        zrd[] values = values();
        w = new zrd[values.length];
        for (zrd zrdVar52 : values) {
            w[zrdVar52.a] = zrdVar52;
        }
    }

    public zrd(String str, int i, int i2, int i3, rvd rvdVar) {
        this.a = i2;
        int i4 = gsd.a[zo8.F(i3)];
        if (i4 == 1 || i4 == 2) {
            Class cls = rvdVar.a;
        }
        if (i3 == 1) {
            int i5 = gsd.b[rvdVar.ordinal()];
        }
    }

    public static zrd[] values() {
        return (zrd[]) x.clone();
    }
}
