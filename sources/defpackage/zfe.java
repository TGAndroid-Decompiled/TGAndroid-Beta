package defpackage;
public final class zfe {
    public static final zfe b = new zfe((byte) 0);
    public static final zfe c = new zfe((byte) 1);
    public static final zfe d = new zfe((byte) 2);
    public static final zfe e = new zfe((byte) 3);
    public static final zfe f = new zfe((byte) 4);
    public static final zfe g = new zfe((byte) 5);
    public static final zfe h = new zfe((byte) 6);
    public static final zfe i = new zfe((byte) 7);
    public final byte a;

    public zfe(byte b2) {
        this.a = b2;
    }

    public final boolean a(int i2) {
        z0f z0fVar = null;
        switch (this.a) {
            case 0:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                z0fVar = bee.REASON_INVALID;
                            }
                        } else {
                            z0fVar = bee.REASON_UPGRADE;
                        }
                    } else {
                        z0fVar = bee.REASON_MISSING;
                    }
                } else {
                    z0fVar = bee.REASON_UNKNOWN;
                }
                if (z0fVar == null) {
                    return false;
                }
                return true;
            case 1:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                z0fVar = dee.RESULT_SKIPPED;
                            }
                        } else {
                            z0fVar = dee.RESULT_FAIL;
                        }
                    } else {
                        z0fVar = dee.RESULT_SUCCESS;
                    }
                } else {
                    z0fVar = dee.RESULT_UNKNOWN;
                }
                if (z0fVar == null) {
                    return false;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            z0fVar = gee.CLASSIFICATION_ALL;
                        }
                    } else {
                        z0fVar = gee.CLASSIFICATION_NONE;
                    }
                } else {
                    z0fVar = gee.CLASSIFICATION_UNKNOWN;
                }
                if (z0fVar == null) {
                    return false;
                }
                return true;
            case 3:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                z0fVar = hee.LANDMARK_CONTOUR;
                            }
                        } else {
                            z0fVar = hee.LANDMARK_ALL;
                        }
                    } else {
                        z0fVar = hee.LANDMARK_NONE;
                    }
                } else {
                    z0fVar = hee.LANDMARK_UNKNOWN;
                }
                if (z0fVar == null) {
                    return false;
                }
                return true;
            case 4:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                z0fVar = iee.MODE_SELFIE;
                            }
                        } else {
                            z0fVar = iee.MODE_FAST;
                        }
                    } else {
                        z0fVar = iee.MODE_ACCURATE;
                    }
                } else {
                    z0fVar = iee.MODE_UNKNOWN;
                }
                if (z0fVar == null) {
                    return false;
                }
                return true;
            case 5:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                z0fVar = nee.FORMAT_MONOCHROME;
                            }
                        } else {
                            z0fVar = nee.FORMAT_RGB8;
                        }
                    } else {
                        z0fVar = nee.FORMAT_LUMINANCE;
                    }
                } else {
                    z0fVar = nee.FORMAT_UNKNOWN;
                }
                if (z0fVar == null) {
                    return false;
                }
                return true;
            case 6:
                switch (i2) {
                    case 0:
                        z0fVar = woe.UNRECOGNIZED;
                        break;
                    case 1:
                        z0fVar = woe.CODE_128;
                        break;
                    case 2:
                        z0fVar = woe.CODE_39;
                        break;
                    case 3:
                        z0fVar = woe.CODE_93;
                        break;
                    case 4:
                        z0fVar = woe.CODABAR;
                        break;
                    case 5:
                        z0fVar = woe.DATA_MATRIX;
                        break;
                    case 6:
                        z0fVar = woe.EAN_13;
                        break;
                    case 7:
                        z0fVar = woe.EAN_8;
                        break;
                    case 8:
                        z0fVar = woe.ITF;
                        break;
                    case 9:
                        z0fVar = woe.QR_CODE;
                        break;
                    case 10:
                        z0fVar = woe.UPC_A;
                        break;
                    case 11:
                        z0fVar = woe.UPC_E;
                        break;
                    case 12:
                        z0fVar = woe.PDF417;
                        break;
                    case 13:
                        z0fVar = woe.AZTEC;
                        break;
                    case 14:
                        z0fVar = woe.DATABAR;
                        break;
                    case 16:
                        z0fVar = woe.TEZ_CODE;
                        break;
                }
                if (z0fVar == null) {
                    return false;
                }
                return true;
            default:
                switch (i2) {
                    case 0:
                        z0fVar = ope.UNKNOWN_FORMAT;
                        break;
                    case 1:
                        z0fVar = ope.CONTACT_INFO;
                        break;
                    case 2:
                        z0fVar = ope.EMAIL;
                        break;
                    case 3:
                        z0fVar = ope.ISBN;
                        break;
                    case 4:
                        z0fVar = ope.PHONE;
                        break;
                    case 5:
                        z0fVar = ope.PRODUCT;
                        break;
                    case 6:
                        z0fVar = ope.SMS;
                        break;
                    case 7:
                        z0fVar = ope.TEXT;
                        break;
                    case 8:
                        z0fVar = ope.URL;
                        break;
                    case 9:
                        z0fVar = ope.WIFI;
                        break;
                    case 10:
                        z0fVar = ope.GEO;
                        break;
                    case 11:
                        z0fVar = ope.CALENDAR_EVENT;
                        break;
                    case 12:
                        z0fVar = ope.DRIVER_LICENSE;
                        break;
                    case 13:
                        z0fVar = ope.BOARDING_PASS;
                        break;
                }
                if (z0fVar == null) {
                    return false;
                }
                return true;
        }
    }
}
