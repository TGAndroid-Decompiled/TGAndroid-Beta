package defpackage;
public final class yrd {
    public static final yrd b;
    public static final yrd c;
    public static final yrd d;
    public static final yrd e;
    public static final yrd f;
    public static final yrd h;
    public static final yrd n;
    public static final yrd r;
    public static final yrd s;
    public static final yrd[] w;
    public static final yrd[] x;
    public final byte a;
    yrd EF0;

    static {
        qvd qvdVar = qvd.DOUBLE;
        yrd yrdVar = new yrd("DOUBLE", 0, 0, 1, qvdVar);
        qvd qvdVar2 = qvd.FLOAT;
        yrd yrdVar2 = new yrd("FLOAT", 1, 1, 1, qvdVar2);
        qvd qvdVar3 = qvd.LONG;
        yrd yrdVar3 = new yrd("INT64", 2, 2, 1, qvdVar3);
        yrd yrdVar4 = new yrd("UINT64", 3, 3, 1, qvdVar3);
        qvd qvdVar4 = qvd.INT;
        yrd yrdVar5 = new yrd("INT32", 4, 4, 1, qvdVar4);
        yrd yrdVar6 = new yrd("FIXED64", 5, 5, 1, qvdVar3);
        yrd yrdVar7 = new yrd("FIXED32", 6, 6, 1, qvdVar4);
        qvd qvdVar5 = qvd.BOOLEAN;
        yrd yrdVar8 = new yrd("BOOL", 7, 7, 1, qvdVar5);
        qvd qvdVar6 = qvd.STRING;
        yrd yrdVar9 = new yrd("STRING", 8, 8, 1, qvdVar6);
        qvd qvdVar7 = qvd.MESSAGE;
        yrd yrdVar10 = new yrd("MESSAGE", 9, 9, 1, qvdVar7);
        b = yrdVar10;
        qvd qvdVar8 = qvd.BYTE_STRING;
        yrd yrdVar11 = new yrd("BYTES", 10, 10, 1, qvdVar8);
        yrd yrdVar12 = new yrd("UINT32", 11, 11, 1, qvdVar4);
        qvd qvdVar9 = qvd.ENUM;
        yrd yrdVar13 = new yrd("ENUM", 12, 12, 1, qvdVar9);
        c = yrdVar13;
        yrd yrdVar14 = new yrd("SFIXED32", 13, 13, 1, qvdVar4);
        yrd yrdVar15 = new yrd("SFIXED64", 14, 14, 1, qvdVar3);
        yrd yrdVar16 = new yrd("SINT32", 15, 15, 1, qvdVar4);
        yrd yrdVar17 = new yrd("SINT64", 16, 16, 1, qvdVar3);
        yrd yrdVar18 = new yrd("GROUP", 17, 17, 1, qvdVar7);
        d = yrdVar18;
        yrd yrdVar19 = new yrd("DOUBLE_LIST", 18, 18, 2, qvdVar);
        e = yrdVar19;
        yrd yrdVar20 = new yrd("FLOAT_LIST", 19, 19, 2, qvdVar2);
        yrd yrdVar21 = new yrd("INT64_LIST", 20, 20, 2, qvdVar3);
        yrd yrdVar22 = new yrd("UINT64_LIST", 21, 21, 2, qvdVar3);
        yrd yrdVar23 = new yrd("INT32_LIST", 22, 22, 2, qvdVar4);
        yrd yrdVar24 = new yrd("FIXED64_LIST", 23, 23, 2, qvdVar3);
        yrd yrdVar25 = new yrd("FIXED32_LIST", 24, 24, 2, qvdVar4);
        yrd yrdVar26 = new yrd("BOOL_LIST", 25, 25, 2, qvdVar5);
        yrd yrdVar27 = new yrd("STRING_LIST", 26, 26, 2, qvdVar6);
        yrd yrdVar28 = new yrd("MESSAGE_LIST", 27, 27, 2, qvdVar7);
        f = yrdVar28;
        yrd yrdVar29 = new yrd("BYTES_LIST", 28, 28, 2, qvdVar8);
        yrd yrdVar30 = new yrd("UINT32_LIST", 29, 29, 2, qvdVar4);
        yrd yrdVar31 = new yrd("ENUM_LIST", 30, 30, 2, qvdVar9);
        h = yrdVar31;
        yrd yrdVar32 = new yrd("SFIXED32_LIST", 31, 31, 2, qvdVar4);
        yrd yrdVar33 = new yrd("SFIXED64_LIST", 32, 32, 2, qvdVar3);
        yrd yrdVar34 = new yrd("SINT32_LIST", 33, 33, 2, qvdVar4);
        yrd yrdVar35 = new yrd("SINT64_LIST", 34, 34, 2, qvdVar3);
        yrd yrdVar36 = new yrd("DOUBLE_LIST_PACKED", 35, 35, 3, qvdVar);
        yrd yrdVar37 = new yrd("FLOAT_LIST_PACKED", 36, 36, 3, qvdVar2);
        yrd yrdVar38 = new yrd("INT64_LIST_PACKED", 37, 37, 3, qvdVar3);
        yrd yrdVar39 = new yrd("UINT64_LIST_PACKED", 38, 38, 3, qvdVar3);
        yrd yrdVar40 = new yrd("INT32_LIST_PACKED", 39, 39, 3, qvdVar4);
        yrd yrdVar41 = new yrd("FIXED64_LIST_PACKED", 40, 40, 3, qvdVar3);
        yrd yrdVar42 = new yrd("FIXED32_LIST_PACKED", 41, 41, 3, qvdVar4);
        yrd yrdVar43 = new yrd("BOOL_LIST_PACKED", 42, 42, 3, qvdVar5);
        yrd yrdVar44 = new yrd("UINT32_LIST_PACKED", 43, 43, 3, qvdVar4);
        yrd yrdVar45 = new yrd("ENUM_LIST_PACKED", 44, 44, 3, qvdVar9);
        n = yrdVar45;
        yrd yrdVar46 = new yrd("SFIXED32_LIST_PACKED", 45, 45, 3, qvdVar4);
        yrd yrdVar47 = new yrd("SFIXED64_LIST_PACKED", 46, 46, 3, qvdVar3);
        yrd yrdVar48 = new yrd("SINT32_LIST_PACKED", 47, 47, 3, qvdVar4);
        yrd yrdVar49 = new yrd("SINT64_LIST_PACKED", 48, 48, 3, qvdVar3);
        yrd yrdVar50 = new yrd("GROUP_LIST", 49, 49, 2, qvdVar7);
        r = yrdVar50;
        yrd yrdVar51 = new yrd("MAP", 50, 50, 4, qvd.VOID);
        s = yrdVar51;
        x = new yrd[]{yrdVar, yrdVar2, yrdVar3, yrdVar4, yrdVar5, yrdVar6, yrdVar7, yrdVar8, yrdVar9, yrdVar10, yrdVar11, yrdVar12, yrdVar13, yrdVar14, yrdVar15, yrdVar16, yrdVar17, yrdVar18, yrdVar19, yrdVar20, yrdVar21, yrdVar22, yrdVar23, yrdVar24, yrdVar25, yrdVar26, yrdVar27, yrdVar28, yrdVar29, yrdVar30, yrdVar31, yrdVar32, yrdVar33, yrdVar34, yrdVar35, yrdVar36, yrdVar37, yrdVar38, yrdVar39, yrdVar40, yrdVar41, yrdVar42, yrdVar43, yrdVar44, yrdVar45, yrdVar46, yrdVar47, yrdVar48, yrdVar49, yrdVar50, yrdVar51};
        yrd[] values = values();
        w = new yrd[values.length];
        for (yrd yrdVar52 : values) {
            w[yrdVar52.a] = yrdVar52;
        }
    }

    public yrd(String str, int i, int i2, int i3, qvd qvdVar) {
        this.a = i2;
        int i4 = fsd.a[yo8.F(i3)];
        if (i4 == 1 || i4 == 2) {
            Class cls = qvdVar.a;
        }
        if (i3 == 1) {
            int i5 = fsd.b[qvdVar.ordinal()];
        }
    }

    public static yrd[] values() {
        return (yrd[]) x.clone();
    }
}
