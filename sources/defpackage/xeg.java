package defpackage;
public final class xeg {
    public static final xeg b = new xeg((byte) 0);
    public static final xeg c = new xeg((byte) 1);
    public static final xeg d = new xeg((byte) 2);
    public static final xeg e = new xeg((byte) 3);
    public static final xeg f = new xeg((byte) 4);
    public static final xeg g = new xeg((byte) 5);
    public static final xeg h = new xeg((byte) 6);
    public static final xeg i = new xeg((byte) 7);
    public final byte a;

    public xeg(byte b2) {
        this.a = b2;
    }

    public final boolean a(int i2) {
        vzg vzgVar = null;
        switch (this.a) {
            case 0:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                vzgVar = zcg.REASON_INVALID;
                            }
                        } else {
                            vzgVar = zcg.REASON_UPGRADE;
                        }
                    } else {
                        vzgVar = zcg.REASON_MISSING;
                    }
                } else {
                    vzgVar = zcg.REASON_UNKNOWN;
                }
                if (vzgVar == null) {
                    return false;
                }
                return true;
            case 1:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                vzgVar = bdg.RESULT_SKIPPED;
                            }
                        } else {
                            vzgVar = bdg.RESULT_FAIL;
                        }
                    } else {
                        vzgVar = bdg.RESULT_SUCCESS;
                    }
                } else {
                    vzgVar = bdg.RESULT_UNKNOWN;
                }
                if (vzgVar == null) {
                    return false;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            vzgVar = edg.CLASSIFICATION_ALL;
                        }
                    } else {
                        vzgVar = edg.CLASSIFICATION_NONE;
                    }
                } else {
                    vzgVar = edg.CLASSIFICATION_UNKNOWN;
                }
                if (vzgVar == null) {
                    return false;
                }
                return true;
            case 3:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                vzgVar = fdg.LANDMARK_CONTOUR;
                            }
                        } else {
                            vzgVar = fdg.LANDMARK_ALL;
                        }
                    } else {
                        vzgVar = fdg.LANDMARK_NONE;
                    }
                } else {
                    vzgVar = fdg.LANDMARK_UNKNOWN;
                }
                if (vzgVar == null) {
                    return false;
                }
                return true;
            case 4:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                vzgVar = gdg.MODE_SELFIE;
                            }
                        } else {
                            vzgVar = gdg.MODE_FAST;
                        }
                    } else {
                        vzgVar = gdg.MODE_ACCURATE;
                    }
                } else {
                    vzgVar = gdg.MODE_UNKNOWN;
                }
                if (vzgVar == null) {
                    return false;
                }
                return true;
            case 5:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                vzgVar = ldg.FORMAT_MONOCHROME;
                            }
                        } else {
                            vzgVar = ldg.FORMAT_RGB8;
                        }
                    } else {
                        vzgVar = ldg.FORMAT_LUMINANCE;
                    }
                } else {
                    vzgVar = ldg.FORMAT_UNKNOWN;
                }
                if (vzgVar == null) {
                    return false;
                }
                return true;
            case 6:
                switch (i2) {
                    case 0:
                        vzgVar = ung.UNRECOGNIZED;
                        break;
                    case 1:
                        vzgVar = ung.CODE_128;
                        break;
                    case 2:
                        vzgVar = ung.CODE_39;
                        break;
                    case 3:
                        vzgVar = ung.CODE_93;
                        break;
                    case 4:
                        vzgVar = ung.CODABAR;
                        break;
                    case 5:
                        vzgVar = ung.DATA_MATRIX;
                        break;
                    case 6:
                        vzgVar = ung.EAN_13;
                        break;
                    case 7:
                        vzgVar = ung.EAN_8;
                        break;
                    case 8:
                        vzgVar = ung.ITF;
                        break;
                    case 9:
                        vzgVar = ung.QR_CODE;
                        break;
                    case 10:
                        vzgVar = ung.UPC_A;
                        break;
                    case 11:
                        vzgVar = ung.UPC_E;
                        break;
                    case 12:
                        vzgVar = ung.PDF417;
                        break;
                    case 13:
                        vzgVar = ung.AZTEC;
                        break;
                    case 14:
                        vzgVar = ung.DATABAR;
                        break;
                    case 16:
                        vzgVar = ung.TEZ_CODE;
                        break;
                }
                if (vzgVar == null) {
                    return false;
                }
                return true;
            default:
                switch (i2) {
                    case 0:
                        vzgVar = log.UNKNOWN_FORMAT;
                        break;
                    case 1:
                        vzgVar = log.CONTACT_INFO;
                        break;
                    case 2:
                        vzgVar = log.EMAIL;
                        break;
                    case 3:
                        vzgVar = log.ISBN;
                        break;
                    case 4:
                        vzgVar = log.PHONE;
                        break;
                    case 5:
                        vzgVar = log.PRODUCT;
                        break;
                    case 6:
                        vzgVar = log.SMS;
                        break;
                    case 7:
                        vzgVar = log.TEXT;
                        break;
                    case 8:
                        vzgVar = log.URL;
                        break;
                    case 9:
                        vzgVar = log.WIFI;
                        break;
                    case 10:
                        vzgVar = log.GEO;
                        break;
                    case 11:
                        vzgVar = log.CALENDAR_EVENT;
                        break;
                    case 12:
                        vzgVar = log.DRIVER_LICENSE;
                        break;
                    case 13:
                        vzgVar = log.BOARDING_PASS;
                        break;
                }
                if (vzgVar == null) {
                    return false;
                }
                return true;
        }
    }
}
