package defpackage;
public final class zce {
    public static final zce b;
    public static final zce c;
    public static final zce[] d;
    public static final zce[] e;
    public final byte a;
    zce EF0;

    static {
        vhe vheVar = vhe.DOUBLE;
        zce zceVar = new zce("DOUBLE", 0, 0, 1, vheVar);
        vhe vheVar2 = vhe.FLOAT;
        zce zceVar2 = new zce("FLOAT", 1, 1, 1, vheVar2);
        vhe vheVar3 = vhe.LONG;
        zce zceVar3 = new zce("INT64", 2, 2, 1, vheVar3);
        zce zceVar4 = new zce("UINT64", 3, 3, 1, vheVar3);
        vhe vheVar4 = vhe.INT;
        zce zceVar5 = new zce("INT32", 4, 4, 1, vheVar4);
        zce zceVar6 = new zce("FIXED64", 5, 5, 1, vheVar3);
        zce zceVar7 = new zce("FIXED32", 6, 6, 1, vheVar4);
        vhe vheVar5 = vhe.BOOLEAN;
        zce zceVar8 = new zce("BOOL", 7, 7, 1, vheVar5);
        vhe vheVar6 = vhe.STRING;
        zce zceVar9 = new zce("STRING", 8, 8, 1, vheVar6);
        vhe vheVar7 = vhe.MESSAGE;
        zce zceVar10 = new zce("MESSAGE", 9, 9, 1, vheVar7);
        vhe vheVar8 = vhe.BYTE_STRING;
        zce zceVar11 = new zce("BYTES", 10, 10, 1, vheVar8);
        zce zceVar12 = new zce("UINT32", 11, 11, 1, vheVar4);
        vhe vheVar9 = vhe.ENUM;
        zce zceVar13 = new zce("ENUM", 12, 12, 1, vheVar9);
        zce zceVar14 = new zce("SFIXED32", 13, 13, 1, vheVar4);
        zce zceVar15 = new zce("SFIXED64", 14, 14, 1, vheVar3);
        zce zceVar16 = new zce("SINT32", 15, 15, 1, vheVar4);
        zce zceVar17 = new zce("SINT64", 16, 16, 1, vheVar3);
        zce zceVar18 = new zce("GROUP", 17, 17, 1, vheVar7);
        zce zceVar19 = new zce("DOUBLE_LIST", 18, 18, 2, vheVar);
        zce zceVar20 = new zce("FLOAT_LIST", 19, 19, 2, vheVar2);
        zce zceVar21 = new zce("INT64_LIST", 20, 20, 2, vheVar3);
        zce zceVar22 = new zce("UINT64_LIST", 21, 21, 2, vheVar3);
        zce zceVar23 = new zce("INT32_LIST", 22, 22, 2, vheVar4);
        zce zceVar24 = new zce("FIXED64_LIST", 23, 23, 2, vheVar3);
        zce zceVar25 = new zce("FIXED32_LIST", 24, 24, 2, vheVar4);
        zce zceVar26 = new zce("BOOL_LIST", 25, 25, 2, vheVar5);
        zce zceVar27 = new zce("STRING_LIST", 26, 26, 2, vheVar6);
        zce zceVar28 = new zce("MESSAGE_LIST", 27, 27, 2, vheVar7);
        zce zceVar29 = new zce("BYTES_LIST", 28, 28, 2, vheVar8);
        zce zceVar30 = new zce("UINT32_LIST", 29, 29, 2, vheVar4);
        zce zceVar31 = new zce("ENUM_LIST", 30, 30, 2, vheVar9);
        zce zceVar32 = new zce("SFIXED32_LIST", 31, 31, 2, vheVar4);
        zce zceVar33 = new zce("SFIXED64_LIST", 32, 32, 2, vheVar3);
        zce zceVar34 = new zce("SINT32_LIST", 33, 33, 2, vheVar4);
        zce zceVar35 = new zce("SINT64_LIST", 34, 34, 2, vheVar3);
        zce zceVar36 = new zce("DOUBLE_LIST_PACKED", 35, 35, 3, vheVar);
        b = zceVar36;
        zce zceVar37 = new zce("FLOAT_LIST_PACKED", 36, 36, 3, vheVar2);
        zce zceVar38 = new zce("INT64_LIST_PACKED", 37, 37, 3, vheVar3);
        zce zceVar39 = new zce("UINT64_LIST_PACKED", 38, 38, 3, vheVar3);
        zce zceVar40 = new zce("INT32_LIST_PACKED", 39, 39, 3, vheVar4);
        zce zceVar41 = new zce("FIXED64_LIST_PACKED", 40, 40, 3, vheVar3);
        zce zceVar42 = new zce("FIXED32_LIST_PACKED", 41, 41, 3, vheVar4);
        zce zceVar43 = new zce("BOOL_LIST_PACKED", 42, 42, 3, vheVar5);
        zce zceVar44 = new zce("UINT32_LIST_PACKED", 43, 43, 3, vheVar4);
        zce zceVar45 = new zce("ENUM_LIST_PACKED", 44, 44, 3, vheVar9);
        zce zceVar46 = new zce("SFIXED32_LIST_PACKED", 45, 45, 3, vheVar4);
        zce zceVar47 = new zce("SFIXED64_LIST_PACKED", 46, 46, 3, vheVar3);
        zce zceVar48 = new zce("SINT32_LIST_PACKED", 47, 47, 3, vheVar4);
        zce zceVar49 = new zce("SINT64_LIST_PACKED", 48, 48, 3, vheVar3);
        c = zceVar49;
        e = new zce[]{zceVar, zceVar2, zceVar3, zceVar4, zceVar5, zceVar6, zceVar7, zceVar8, zceVar9, zceVar10, zceVar11, zceVar12, zceVar13, zceVar14, zceVar15, zceVar16, zceVar17, zceVar18, zceVar19, zceVar20, zceVar21, zceVar22, zceVar23, zceVar24, zceVar25, zceVar26, zceVar27, zceVar28, zceVar29, zceVar30, zceVar31, zceVar32, zceVar33, zceVar34, zceVar35, zceVar36, zceVar37, zceVar38, zceVar39, zceVar40, zceVar41, zceVar42, zceVar43, zceVar44, zceVar45, zceVar46, zceVar47, zceVar48, zceVar49, new zce("GROUP_LIST", 49, 49, 2, vheVar7), new zce("MAP", 50, 50, 4, vhe.VOID)};
        zce[] values = values();
        d = new zce[values.length];
        for (zce zceVar50 : values) {
            d[zceVar50.a] = zceVar50;
        }
    }

    public zce(String str, int i, int i2, int i3, vhe vheVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 != 1) {
            if (i4 == 3) {
                Class cls = vheVar.a;
            }
        } else {
            Class cls2 = vheVar.a;
        }
        if (i3 == 1) {
            vhe vheVar2 = vhe.VOID;
            vheVar.ordinal();
        }
    }

    public static zce[] values() {
        return (zce[]) e.clone();
    }
}
