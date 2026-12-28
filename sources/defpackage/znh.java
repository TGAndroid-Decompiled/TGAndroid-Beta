package defpackage;
public final class znh {
    public static final znh b;
    public static final znh c;
    public static final znh[] d;
    public static final znh[] e;
    public final byte a;
    znh EF0;

    static {
        qrh qrhVar = qrh.DOUBLE;
        znh znhVar = new znh("DOUBLE", 0, 0, 1, qrhVar);
        qrh qrhVar2 = qrh.FLOAT;
        znh znhVar2 = new znh("FLOAT", 1, 1, 1, qrhVar2);
        qrh qrhVar3 = qrh.LONG;
        znh znhVar3 = new znh("INT64", 2, 2, 1, qrhVar3);
        znh znhVar4 = new znh("UINT64", 3, 3, 1, qrhVar3);
        qrh qrhVar4 = qrh.INT;
        znh znhVar5 = new znh("INT32", 4, 4, 1, qrhVar4);
        znh znhVar6 = new znh("FIXED64", 5, 5, 1, qrhVar3);
        znh znhVar7 = new znh("FIXED32", 6, 6, 1, qrhVar4);
        qrh qrhVar5 = qrh.BOOLEAN;
        znh znhVar8 = new znh("BOOL", 7, 7, 1, qrhVar5);
        qrh qrhVar6 = qrh.STRING;
        znh znhVar9 = new znh("STRING", 8, 8, 1, qrhVar6);
        qrh qrhVar7 = qrh.MESSAGE;
        znh znhVar10 = new znh("MESSAGE", 9, 9, 1, qrhVar7);
        qrh qrhVar8 = qrh.BYTE_STRING;
        znh znhVar11 = new znh("BYTES", 10, 10, 1, qrhVar8);
        znh znhVar12 = new znh("UINT32", 11, 11, 1, qrhVar4);
        qrh qrhVar9 = qrh.ENUM;
        znh znhVar13 = new znh("ENUM", 12, 12, 1, qrhVar9);
        znh znhVar14 = new znh("SFIXED32", 13, 13, 1, qrhVar4);
        znh znhVar15 = new znh("SFIXED64", 14, 14, 1, qrhVar3);
        znh znhVar16 = new znh("SINT32", 15, 15, 1, qrhVar4);
        znh znhVar17 = new znh("SINT64", 16, 16, 1, qrhVar3);
        znh znhVar18 = new znh("GROUP", 17, 17, 1, qrhVar7);
        znh znhVar19 = new znh("DOUBLE_LIST", 18, 18, 2, qrhVar);
        znh znhVar20 = new znh("FLOAT_LIST", 19, 19, 2, qrhVar2);
        znh znhVar21 = new znh("INT64_LIST", 20, 20, 2, qrhVar3);
        znh znhVar22 = new znh("UINT64_LIST", 21, 21, 2, qrhVar3);
        znh znhVar23 = new znh("INT32_LIST", 22, 22, 2, qrhVar4);
        znh znhVar24 = new znh("FIXED64_LIST", 23, 23, 2, qrhVar3);
        znh znhVar25 = new znh("FIXED32_LIST", 24, 24, 2, qrhVar4);
        znh znhVar26 = new znh("BOOL_LIST", 25, 25, 2, qrhVar5);
        znh znhVar27 = new znh("STRING_LIST", 26, 26, 2, qrhVar6);
        znh znhVar28 = new znh("MESSAGE_LIST", 27, 27, 2, qrhVar7);
        znh znhVar29 = new znh("BYTES_LIST", 28, 28, 2, qrhVar8);
        znh znhVar30 = new znh("UINT32_LIST", 29, 29, 2, qrhVar4);
        znh znhVar31 = new znh("ENUM_LIST", 30, 30, 2, qrhVar9);
        znh znhVar32 = new znh("SFIXED32_LIST", 31, 31, 2, qrhVar4);
        znh znhVar33 = new znh("SFIXED64_LIST", 32, 32, 2, qrhVar3);
        znh znhVar34 = new znh("SINT32_LIST", 33, 33, 2, qrhVar4);
        znh znhVar35 = new znh("SINT64_LIST", 34, 34, 2, qrhVar3);
        znh znhVar36 = new znh("DOUBLE_LIST_PACKED", 35, 35, 3, qrhVar);
        b = znhVar36;
        znh znhVar37 = new znh("FLOAT_LIST_PACKED", 36, 36, 3, qrhVar2);
        znh znhVar38 = new znh("INT64_LIST_PACKED", 37, 37, 3, qrhVar3);
        znh znhVar39 = new znh("UINT64_LIST_PACKED", 38, 38, 3, qrhVar3);
        znh znhVar40 = new znh("INT32_LIST_PACKED", 39, 39, 3, qrhVar4);
        znh znhVar41 = new znh("FIXED64_LIST_PACKED", 40, 40, 3, qrhVar3);
        znh znhVar42 = new znh("FIXED32_LIST_PACKED", 41, 41, 3, qrhVar4);
        znh znhVar43 = new znh("BOOL_LIST_PACKED", 42, 42, 3, qrhVar5);
        znh znhVar44 = new znh("UINT32_LIST_PACKED", 43, 43, 3, qrhVar4);
        znh znhVar45 = new znh("ENUM_LIST_PACKED", 44, 44, 3, qrhVar9);
        znh znhVar46 = new znh("SFIXED32_LIST_PACKED", 45, 45, 3, qrhVar4);
        znh znhVar47 = new znh("SFIXED64_LIST_PACKED", 46, 46, 3, qrhVar3);
        znh znhVar48 = new znh("SINT32_LIST_PACKED", 47, 47, 3, qrhVar4);
        znh znhVar49 = new znh("SINT64_LIST_PACKED", 48, 48, 3, qrhVar3);
        c = znhVar49;
        e = new znh[]{znhVar, znhVar2, znhVar3, znhVar4, znhVar5, znhVar6, znhVar7, znhVar8, znhVar9, znhVar10, znhVar11, znhVar12, znhVar13, znhVar14, znhVar15, znhVar16, znhVar17, znhVar18, znhVar19, znhVar20, znhVar21, znhVar22, znhVar23, znhVar24, znhVar25, znhVar26, znhVar27, znhVar28, znhVar29, znhVar30, znhVar31, znhVar32, znhVar33, znhVar34, znhVar35, znhVar36, znhVar37, znhVar38, znhVar39, znhVar40, znhVar41, znhVar42, znhVar43, znhVar44, znhVar45, znhVar46, znhVar47, znhVar48, znhVar49, new znh("GROUP_LIST", 49, 49, 2, qrhVar7), new znh("MAP", 50, 50, 4, qrh.VOID)};
        znh[] values = values();
        d = new znh[values.length];
        for (znh znhVar50 : values) {
            d[znhVar50.a] = znhVar50;
        }
    }

    public znh(String str, int i, int i2, int i3, qrh qrhVar) {
        this.a = i2;
        int i4 = joh.a[vs8.F(i3)];
        if (i4 != 1) {
            if (i4 == 2) {
                Class cls = qrhVar.a;
            }
        } else {
            Class cls2 = qrhVar.a;
        }
        if (i3 == 1) {
            int i5 = joh.b[qrhVar.ordinal()];
        }
    }

    public static znh[] values() {
        return (znh[]) e.clone();
    }
}
