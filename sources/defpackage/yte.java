package defpackage;
public final class yte {
    public static final yte b;
    public static final yte c;
    public static final yte[] d;
    public static final yte[] e;
    public final byte a;
    yte EF0;

    static {
        pxe pxeVar = pxe.DOUBLE;
        yte yteVar = new yte("DOUBLE", 0, 0, 1, pxeVar);
        pxe pxeVar2 = pxe.FLOAT;
        yte yteVar2 = new yte("FLOAT", 1, 1, 1, pxeVar2);
        pxe pxeVar3 = pxe.LONG;
        yte yteVar3 = new yte("INT64", 2, 2, 1, pxeVar3);
        yte yteVar4 = new yte("UINT64", 3, 3, 1, pxeVar3);
        pxe pxeVar4 = pxe.INT;
        yte yteVar5 = new yte("INT32", 4, 4, 1, pxeVar4);
        yte yteVar6 = new yte("FIXED64", 5, 5, 1, pxeVar3);
        yte yteVar7 = new yte("FIXED32", 6, 6, 1, pxeVar4);
        pxe pxeVar5 = pxe.BOOLEAN;
        yte yteVar8 = new yte("BOOL", 7, 7, 1, pxeVar5);
        pxe pxeVar6 = pxe.STRING;
        yte yteVar9 = new yte("STRING", 8, 8, 1, pxeVar6);
        pxe pxeVar7 = pxe.MESSAGE;
        yte yteVar10 = new yte("MESSAGE", 9, 9, 1, pxeVar7);
        pxe pxeVar8 = pxe.BYTE_STRING;
        yte yteVar11 = new yte("BYTES", 10, 10, 1, pxeVar8);
        yte yteVar12 = new yte("UINT32", 11, 11, 1, pxeVar4);
        pxe pxeVar9 = pxe.ENUM;
        yte yteVar13 = new yte("ENUM", 12, 12, 1, pxeVar9);
        yte yteVar14 = new yte("SFIXED32", 13, 13, 1, pxeVar4);
        yte yteVar15 = new yte("SFIXED64", 14, 14, 1, pxeVar3);
        yte yteVar16 = new yte("SINT32", 15, 15, 1, pxeVar4);
        yte yteVar17 = new yte("SINT64", 16, 16, 1, pxeVar3);
        yte yteVar18 = new yte("GROUP", 17, 17, 1, pxeVar7);
        yte yteVar19 = new yte("DOUBLE_LIST", 18, 18, 2, pxeVar);
        yte yteVar20 = new yte("FLOAT_LIST", 19, 19, 2, pxeVar2);
        yte yteVar21 = new yte("INT64_LIST", 20, 20, 2, pxeVar3);
        yte yteVar22 = new yte("UINT64_LIST", 21, 21, 2, pxeVar3);
        yte yteVar23 = new yte("INT32_LIST", 22, 22, 2, pxeVar4);
        yte yteVar24 = new yte("FIXED64_LIST", 23, 23, 2, pxeVar3);
        yte yteVar25 = new yte("FIXED32_LIST", 24, 24, 2, pxeVar4);
        yte yteVar26 = new yte("BOOL_LIST", 25, 25, 2, pxeVar5);
        yte yteVar27 = new yte("STRING_LIST", 26, 26, 2, pxeVar6);
        yte yteVar28 = new yte("MESSAGE_LIST", 27, 27, 2, pxeVar7);
        yte yteVar29 = new yte("BYTES_LIST", 28, 28, 2, pxeVar8);
        yte yteVar30 = new yte("UINT32_LIST", 29, 29, 2, pxeVar4);
        yte yteVar31 = new yte("ENUM_LIST", 30, 30, 2, pxeVar9);
        yte yteVar32 = new yte("SFIXED32_LIST", 31, 31, 2, pxeVar4);
        yte yteVar33 = new yte("SFIXED64_LIST", 32, 32, 2, pxeVar3);
        yte yteVar34 = new yte("SINT32_LIST", 33, 33, 2, pxeVar4);
        yte yteVar35 = new yte("SINT64_LIST", 34, 34, 2, pxeVar3);
        yte yteVar36 = new yte("DOUBLE_LIST_PACKED", 35, 35, 3, pxeVar);
        b = yteVar36;
        yte yteVar37 = new yte("FLOAT_LIST_PACKED", 36, 36, 3, pxeVar2);
        yte yteVar38 = new yte("INT64_LIST_PACKED", 37, 37, 3, pxeVar3);
        yte yteVar39 = new yte("UINT64_LIST_PACKED", 38, 38, 3, pxeVar3);
        yte yteVar40 = new yte("INT32_LIST_PACKED", 39, 39, 3, pxeVar4);
        yte yteVar41 = new yte("FIXED64_LIST_PACKED", 40, 40, 3, pxeVar3);
        yte yteVar42 = new yte("FIXED32_LIST_PACKED", 41, 41, 3, pxeVar4);
        yte yteVar43 = new yte("BOOL_LIST_PACKED", 42, 42, 3, pxeVar5);
        yte yteVar44 = new yte("UINT32_LIST_PACKED", 43, 43, 3, pxeVar4);
        yte yteVar45 = new yte("ENUM_LIST_PACKED", 44, 44, 3, pxeVar9);
        yte yteVar46 = new yte("SFIXED32_LIST_PACKED", 45, 45, 3, pxeVar4);
        yte yteVar47 = new yte("SFIXED64_LIST_PACKED", 46, 46, 3, pxeVar3);
        yte yteVar48 = new yte("SINT32_LIST_PACKED", 47, 47, 3, pxeVar4);
        yte yteVar49 = new yte("SINT64_LIST_PACKED", 48, 48, 3, pxeVar3);
        c = yteVar49;
        e = new yte[]{yteVar, yteVar2, yteVar3, yteVar4, yteVar5, yteVar6, yteVar7, yteVar8, yteVar9, yteVar10, yteVar11, yteVar12, yteVar13, yteVar14, yteVar15, yteVar16, yteVar17, yteVar18, yteVar19, yteVar20, yteVar21, yteVar22, yteVar23, yteVar24, yteVar25, yteVar26, yteVar27, yteVar28, yteVar29, yteVar30, yteVar31, yteVar32, yteVar33, yteVar34, yteVar35, yteVar36, yteVar37, yteVar38, yteVar39, yteVar40, yteVar41, yteVar42, yteVar43, yteVar44, yteVar45, yteVar46, yteVar47, yteVar48, yteVar49, new yte("GROUP_LIST", 49, 49, 2, pxeVar7), new yte("MAP", 50, 50, 4, pxe.VOID)};
        yte[] values = values();
        d = new yte[values.length];
        for (yte yteVar50 : values) {
            d[yteVar50.a] = yteVar50;
        }
    }

    public yte(String str, int i, int i2, int i3, pxe pxeVar) {
        this.a = i2;
        int i4 = iue.a[um8.F(i3)];
        if (i4 != 1) {
            if (i4 == 2) {
                Class cls = pxeVar.a;
            }
        } else {
            Class cls2 = pxeVar.a;
        }
        if (i3 == 1) {
            int i5 = iue.b[pxeVar.ordinal()];
        }
    }

    public static yte[] values() {
        return (yte[]) e.clone();
    }
}
