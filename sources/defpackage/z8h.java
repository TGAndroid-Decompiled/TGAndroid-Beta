package defpackage;
public final class z8h {
    public static final z8h b = new z8h((byte) 0);
    public static final z8h c = new z8h((byte) 1);
    public static final z8h d = new z8h((byte) 2);
    public static final z8h e = new z8h((byte) 3);
    public static final z8h f = new z8h((byte) 4);
    public static final z8h g = new z8h((byte) 5);
    public static final z8h h = new z8h((byte) 6);
    public static final z8h i = new z8h((byte) 7);
    public final byte a;

    public z8h(byte b2) {
        this.a = b2;
    }

    public final boolean a(int i2) {
        Enum r4 = null;
        switch (this.a) {
            case 0:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                r4 = b7h.REASON_INVALID;
                            }
                        } else {
                            r4 = b7h.REASON_UPGRADE;
                        }
                    } else {
                        r4 = b7h.REASON_MISSING;
                    }
                } else {
                    r4 = b7h.REASON_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 1:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                r4 = d7h.RESULT_SKIPPED;
                            }
                        } else {
                            r4 = d7h.RESULT_FAIL;
                        }
                    } else {
                        r4 = d7h.RESULT_SUCCESS;
                    }
                } else {
                    r4 = d7h.RESULT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            r4 = g7h.CLASSIFICATION_ALL;
                        }
                    } else {
                        r4 = g7h.CLASSIFICATION_NONE;
                    }
                } else {
                    r4 = g7h.CLASSIFICATION_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 3:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                r4 = h7h.LANDMARK_CONTOUR;
                            }
                        } else {
                            r4 = h7h.LANDMARK_ALL;
                        }
                    } else {
                        r4 = h7h.LANDMARK_NONE;
                    }
                } else {
                    r4 = h7h.LANDMARK_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 4:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                r4 = i7h.MODE_SELFIE;
                            }
                        } else {
                            r4 = i7h.MODE_FAST;
                        }
                    } else {
                        r4 = i7h.MODE_ACCURATE;
                    }
                } else {
                    r4 = i7h.MODE_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 5:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                r4 = n7h.FORMAT_MONOCHROME;
                            }
                        } else {
                            r4 = n7h.FORMAT_RGB8;
                        }
                    } else {
                        r4 = n7h.FORMAT_LUMINANCE;
                    }
                } else {
                    r4 = n7h.FORMAT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 6:
                switch (i2) {
                    case 0:
                        r4 = vhh.UNRECOGNIZED;
                        break;
                    case 1:
                        r4 = vhh.CODE_128;
                        break;
                    case 2:
                        r4 = vhh.CODE_39;
                        break;
                    case 3:
                        r4 = vhh.CODE_93;
                        break;
                    case 4:
                        r4 = vhh.CODABAR;
                        break;
                    case 5:
                        r4 = vhh.DATA_MATRIX;
                        break;
                    case 6:
                        r4 = vhh.EAN_13;
                        break;
                    case 7:
                        r4 = vhh.EAN_8;
                        break;
                    case 8:
                        r4 = vhh.ITF;
                        break;
                    case 9:
                        r4 = vhh.QR_CODE;
                        break;
                    case 10:
                        r4 = vhh.UPC_A;
                        break;
                    case 11:
                        r4 = vhh.UPC_E;
                        break;
                    case 12:
                        r4 = vhh.PDF417;
                        break;
                    case 13:
                        r4 = vhh.AZTEC;
                        break;
                    case 14:
                        r4 = vhh.DATABAR;
                        break;
                    case 16:
                        r4 = vhh.TEZ_CODE;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            default:
                switch (i2) {
                    case 0:
                        r4 = mih.UNKNOWN_FORMAT;
                        break;
                    case 1:
                        r4 = mih.CONTACT_INFO;
                        break;
                    case 2:
                        r4 = mih.EMAIL;
                        break;
                    case 3:
                        r4 = mih.ISBN;
                        break;
                    case 4:
                        r4 = mih.PHONE;
                        break;
                    case 5:
                        r4 = mih.PRODUCT;
                        break;
                    case 6:
                        r4 = mih.SMS;
                        break;
                    case 7:
                        r4 = mih.TEXT;
                        break;
                    case 8:
                        r4 = mih.URL;
                        break;
                    case 9:
                        r4 = mih.WIFI;
                        break;
                    case 10:
                        r4 = mih.GEO;
                        break;
                    case 11:
                        r4 = mih.CALENDAR_EVENT;
                        break;
                    case 12:
                        r4 = mih.DRIVER_LICENSE;
                        break;
                    case 13:
                        r4 = mih.BOARDING_PASS;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
        }
    }
}
