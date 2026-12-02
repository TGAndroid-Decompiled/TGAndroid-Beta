package defpackage;
public final class zsd {
    public static final zsd b;
    public static final zsd c;
    public static final zsd d;
    public static final zsd e;
    public static final zsd f;
    public static final zsd h;
    public static final zsd n;
    public static final zsd r;
    public static final zsd s;
    public static final zsd[] w;
    public static final zsd[] x;
    public final byte a;
    zsd EF0;

    static {
        qwd qwdVar = qwd.DOUBLE;
        zsd zsdVar = new zsd("DOUBLE", 0, 0, 1, qwdVar);
        qwd qwdVar2 = qwd.FLOAT;
        zsd zsdVar2 = new zsd("FLOAT", 1, 1, 1, qwdVar2);
        qwd qwdVar3 = qwd.LONG;
        zsd zsdVar3 = new zsd("INT64", 2, 2, 1, qwdVar3);
        zsd zsdVar4 = new zsd("UINT64", 3, 3, 1, qwdVar3);
        qwd qwdVar4 = qwd.INT;
        zsd zsdVar5 = new zsd("INT32", 4, 4, 1, qwdVar4);
        zsd zsdVar6 = new zsd("FIXED64", 5, 5, 1, qwdVar3);
        zsd zsdVar7 = new zsd("FIXED32", 6, 6, 1, qwdVar4);
        qwd qwdVar5 = qwd.BOOLEAN;
        zsd zsdVar8 = new zsd("BOOL", 7, 7, 1, qwdVar5);
        qwd qwdVar6 = qwd.STRING;
        zsd zsdVar9 = new zsd("STRING", 8, 8, 1, qwdVar6);
        qwd qwdVar7 = qwd.MESSAGE;
        zsd zsdVar10 = new zsd("MESSAGE", 9, 9, 1, qwdVar7);
        b = zsdVar10;
        qwd qwdVar8 = qwd.BYTE_STRING;
        zsd zsdVar11 = new zsd("BYTES", 10, 10, 1, qwdVar8);
        zsd zsdVar12 = new zsd("UINT32", 11, 11, 1, qwdVar4);
        qwd qwdVar9 = qwd.ENUM;
        zsd zsdVar13 = new zsd("ENUM", 12, 12, 1, qwdVar9);
        c = zsdVar13;
        zsd zsdVar14 = new zsd("SFIXED32", 13, 13, 1, qwdVar4);
        zsd zsdVar15 = new zsd("SFIXED64", 14, 14, 1, qwdVar3);
        zsd zsdVar16 = new zsd("SINT32", 15, 15, 1, qwdVar4);
        zsd zsdVar17 = new zsd("SINT64", 16, 16, 1, qwdVar3);
        zsd zsdVar18 = new zsd("GROUP", 17, 17, 1, qwdVar7);
        d = zsdVar18;
        zsd zsdVar19 = new zsd("DOUBLE_LIST", 18, 18, 2, qwdVar);
        e = zsdVar19;
        zsd zsdVar20 = new zsd("FLOAT_LIST", 19, 19, 2, qwdVar2);
        zsd zsdVar21 = new zsd("INT64_LIST", 20, 20, 2, qwdVar3);
        zsd zsdVar22 = new zsd("UINT64_LIST", 21, 21, 2, qwdVar3);
        zsd zsdVar23 = new zsd("INT32_LIST", 22, 22, 2, qwdVar4);
        zsd zsdVar24 = new zsd("FIXED64_LIST", 23, 23, 2, qwdVar3);
        zsd zsdVar25 = new zsd("FIXED32_LIST", 24, 24, 2, qwdVar4);
        zsd zsdVar26 = new zsd("BOOL_LIST", 25, 25, 2, qwdVar5);
        zsd zsdVar27 = new zsd("STRING_LIST", 26, 26, 2, qwdVar6);
        zsd zsdVar28 = new zsd("MESSAGE_LIST", 27, 27, 2, qwdVar7);
        f = zsdVar28;
        zsd zsdVar29 = new zsd("BYTES_LIST", 28, 28, 2, qwdVar8);
        zsd zsdVar30 = new zsd("UINT32_LIST", 29, 29, 2, qwdVar4);
        zsd zsdVar31 = new zsd("ENUM_LIST", 30, 30, 2, qwdVar9);
        h = zsdVar31;
        zsd zsdVar32 = new zsd("SFIXED32_LIST", 31, 31, 2, qwdVar4);
        zsd zsdVar33 = new zsd("SFIXED64_LIST", 32, 32, 2, qwdVar3);
        zsd zsdVar34 = new zsd("SINT32_LIST", 33, 33, 2, qwdVar4);
        zsd zsdVar35 = new zsd("SINT64_LIST", 34, 34, 2, qwdVar3);
        zsd zsdVar36 = new zsd("DOUBLE_LIST_PACKED", 35, 35, 3, qwdVar);
        zsd zsdVar37 = new zsd("FLOAT_LIST_PACKED", 36, 36, 3, qwdVar2);
        zsd zsdVar38 = new zsd("INT64_LIST_PACKED", 37, 37, 3, qwdVar3);
        zsd zsdVar39 = new zsd("UINT64_LIST_PACKED", 38, 38, 3, qwdVar3);
        zsd zsdVar40 = new zsd("INT32_LIST_PACKED", 39, 39, 3, qwdVar4);
        zsd zsdVar41 = new zsd("FIXED64_LIST_PACKED", 40, 40, 3, qwdVar3);
        zsd zsdVar42 = new zsd("FIXED32_LIST_PACKED", 41, 41, 3, qwdVar4);
        zsd zsdVar43 = new zsd("BOOL_LIST_PACKED", 42, 42, 3, qwdVar5);
        zsd zsdVar44 = new zsd("UINT32_LIST_PACKED", 43, 43, 3, qwdVar4);
        zsd zsdVar45 = new zsd("ENUM_LIST_PACKED", 44, 44, 3, qwdVar9);
        n = zsdVar45;
        zsd zsdVar46 = new zsd("SFIXED32_LIST_PACKED", 45, 45, 3, qwdVar4);
        zsd zsdVar47 = new zsd("SFIXED64_LIST_PACKED", 46, 46, 3, qwdVar3);
        zsd zsdVar48 = new zsd("SINT32_LIST_PACKED", 47, 47, 3, qwdVar4);
        zsd zsdVar49 = new zsd("SINT64_LIST_PACKED", 48, 48, 3, qwdVar3);
        zsd zsdVar50 = new zsd("GROUP_LIST", 49, 49, 2, qwdVar7);
        r = zsdVar50;
        zsd zsdVar51 = new zsd("MAP", 50, 50, 4, qwd.VOID);
        s = zsdVar51;
        x = new zsd[]{zsdVar, zsdVar2, zsdVar3, zsdVar4, zsdVar5, zsdVar6, zsdVar7, zsdVar8, zsdVar9, zsdVar10, zsdVar11, zsdVar12, zsdVar13, zsdVar14, zsdVar15, zsdVar16, zsdVar17, zsdVar18, zsdVar19, zsdVar20, zsdVar21, zsdVar22, zsdVar23, zsdVar24, zsdVar25, zsdVar26, zsdVar27, zsdVar28, zsdVar29, zsdVar30, zsdVar31, zsdVar32, zsdVar33, zsdVar34, zsdVar35, zsdVar36, zsdVar37, zsdVar38, zsdVar39, zsdVar40, zsdVar41, zsdVar42, zsdVar43, zsdVar44, zsdVar45, zsdVar46, zsdVar47, zsdVar48, zsdVar49, zsdVar50, zsdVar51};
        zsd[] values = values();
        w = new zsd[values.length];
        for (zsd zsdVar52 : values) {
            w[zsdVar52.a] = zsdVar52;
        }
    }

    public zsd(String str, int i, int i2, int i3, qwd qwdVar) {
        this.a = i2;
        int i4 = gtd.a[op8.F(i3)];
        if (i4 == 1 || i4 == 2) {
            Class cls = qwdVar.a;
        }
        if (i3 == 1) {
            int i5 = gtd.b[qwdVar.ordinal()];
        }
    }

    public static zsd[] values() {
        return (zsd[]) x.clone();
    }
}
