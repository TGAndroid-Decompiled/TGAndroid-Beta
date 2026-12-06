package org.telegram.messenger.video;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
public class MP4Builder {
    private boolean splitMdat;
    private boolean wasFirstVideoFrame;
    private InterleaveChunkMdat mdat = null;
    private Mp4Movie currentMp4Movie = null;
    private FileOutputStream fos = null;
    private FileChannel fc = null;
    private long dataOffset = 0;
    private long wroteSinceLastMdat = 0;
    private boolean writeNewMdat = true;
    private HashMap<Track, long[]> track2SampleSizes = new HashMap<>();
    private ByteBuffer sizeBuffer = null;
    private boolean allowSyncFiles = true;

    private void flushCurrentMdat() {
        long position = this.fc.position();
        this.fc.position(this.mdat.getOffset());
        this.mdat.getBox(this.fc);
        this.fc.position(position);
        this.mdat.setDataOffset(0L);
        this.mdat.setContentSize(0L);
        this.fos.flush();
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
    }

    public static long gcd(long j, long j2) {
        if (j2 == 0) {
            return j;
        }
        return gcd(j2, j % j2);
    }

    public int addTrack(MediaFormat mediaFormat, boolean z) {
        return this.currentMp4Movie.addTrack(mediaFormat, z);
    }

    public void createCtts(Track track, d0a d0aVar) {
        int[] sampleCompositions = track.getSampleCompositions();
        if (sampleCompositions == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ft2 ft2Var = null;
        for (int i : sampleCompositions) {
            if (ft2Var != null && ft2Var.b == i) {
                ft2Var.a++;
            } else {
                ft2Var = new ft2(1, i);
                arrayList.add(ft2Var);
            }
        }
        ?? z1Var = new z1("ctts");
        z1Var.e = Collections.EMPTY_LIST;
        iq1.s(ya4.c(gt2.f, z1Var, z1Var, arrayList));
        z1Var.e = arrayList;
        d0aVar.a(z1Var);
    }

    public pg4 createFileTypeBox(boolean z) {
        String str;
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        if (z) {
            str = "hvc1";
        } else {
            str = "avc1";
        }
        linkedList.add(str);
        linkedList.add("mp41");
        ?? z1Var = new z1("ftyp");
        List list = Collections.EMPTY_LIST;
        z1Var.a = "isom";
        z1Var.b = 512L;
        z1Var.c = linkedList;
        return z1Var;
    }

    public MP4Builder createMovie(Mp4Movie mp4Movie, boolean z, boolean z2) {
        this.currentMp4Movie = mp4Movie;
        FileOutputStream fileOutputStream = new FileOutputStream(mp4Movie.getCacheFile());
        this.fos = fileOutputStream;
        this.fc = fileOutputStream.getChannel();
        pg4 createFileTypeBox = createFileTypeBox(z2);
        createFileTypeBox.getBox(this.fc);
        long size = createFileTypeBox.getSize() + this.dataOffset;
        this.dataOffset = size;
        this.wroteSinceLastMdat += size;
        this.splitMdat = z;
        this.mdat = new InterleaveChunkMdat(0);
        this.sizeBuffer = ByteBuffer.allocateDirect(4);
        return this;
    }

    public im7 createMovieBox(Mp4Movie mp4Movie) {
        ?? b2Var = new b2("moov");
        ?? z1Var = new z1("mvhd");
        z1Var.r = 1.0d;
        z1Var.s = 1.0f;
        eq6 eq6Var = eq6.j;
        z1Var.w = eq6Var;
        Date date = new Date();
        iq1.s(ya4.c(jm7.R, z1Var, z1Var, date));
        z1Var.e = date;
        long j = 4294967296L;
        if (kqe.a(date) >= 4294967296L) {
            z1Var.h();
        }
        Date date2 = new Date();
        iq1.s(ya4.c(jm7.S, z1Var, z1Var, date2));
        z1Var.f = date2;
        if (kqe.a(date2) >= 4294967296L) {
            z1Var.h();
        }
        iq1.s(ya4.c(jm7.V, z1Var, z1Var, eq6Var));
        z1Var.w = eq6Var;
        long timescale = getTimescale(mp4Movie);
        ArrayList<Track> tracks = mp4Movie.getTracks();
        int size = tracks.size();
        int i = 0;
        long j2 = 0;
        int i2 = 0;
        while (i2 < size) {
            Track track = tracks.get(i2);
            i2++;
            Track track2 = track;
            track2.prepare();
            long j3 = j;
            long duration = (track2.getDuration() * timescale) / track2.getTimeScale();
            if (duration > j2) {
                j2 = duration;
            }
            j = j3;
        }
        long j4 = j;
        iq1.s(ya4.c(jm7.U, z1Var, z1Var, new Long(j2)));
        z1Var.n = j2;
        if (j2 >= j4) {
            z1Var.h();
        }
        iq1.s(ya4.c(jm7.T, z1Var, z1Var, new Long(timescale)));
        z1Var.h = timescale;
        long size2 = mp4Movie.getTracks().size() + 1;
        iq1.s(ya4.c(jm7.W, z1Var, z1Var, new Long(size2)));
        z1Var.x = size2;
        b2Var.a(z1Var);
        ArrayList<Track> tracks2 = mp4Movie.getTracks();
        int size3 = tracks2.size();
        while (i < size3) {
            Track track3 = tracks2.get(i);
            i++;
            b2Var.a(createTrackBox(track3, mp4Movie));
        }
        return b2Var;
    }

    public uz0 createStbl(Track track) {
        ?? b2Var = new b2("stbl");
        createStsd(track, b2Var);
        createStts(track, b2Var);
        createCtts(track, b2Var);
        createStss(track, b2Var);
        createStsc(track, b2Var);
        createStsz(track, b2Var);
        createStco(track, b2Var);
        return b2Var;
    }

    public void createStco(Track track, d0a d0aVar) {
        ArrayList arrayList = new ArrayList();
        ArrayList<Sample> samples = track.getSamples();
        int size = samples.size();
        long j = -1;
        int i = 0;
        while (i < size) {
            Sample sample = samples.get(i);
            i++;
            Sample sample2 = sample;
            long offset = sample2.getOffset();
            if (j != -1 && j != offset) {
                j = -1;
            }
            if (j == -1) {
                arrayList.add(Long.valueOf(offset));
            }
            j = sample2.getSize() + offset;
        }
        long[] jArr = new long[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            jArr[i2] = ((Long) arrayList.get(i2)).longValue();
        }
        ?? z1Var = new z1("stco");
        z1Var.f = new long[0];
        iq1.s(ya4.c(c8b.n, z1Var, z1Var, jArr));
        z1Var.f = jArr;
        d0aVar.a(z1Var);
    }

    public void createStsc(Track track, d0a d0aVar) {
        ?? z1Var = new z1("stsc");
        z1Var.e = Collections.EMPTY_LIST;
        LinkedList linkedList = new LinkedList();
        iq1.s(ya4.c(f0a.h, z1Var, z1Var, linkedList));
        z1Var.e = linkedList;
        int size = track.getSamples().size();
        int i = -1;
        int i2 = 1;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Sample sample = track.getSamples().get(i4);
            long size2 = sample.getSize() + sample.getOffset();
            i3++;
            if (i4 == size - 1 || size2 != track.getSamples().get(i4 + 1).getOffset()) {
                if (i != i3) {
                    iq1.s(ya4.b(f0a.f, z1Var, z1Var));
                    z1Var.e.add(new e0a(i2, i3, 1L));
                    i = i3;
                }
                i2++;
                i3 = 0;
            }
        }
        d0aVar.a(z1Var);
    }

    public void createStsd(Track track, d0a d0aVar) {
        d0aVar.a(track.getSampleDescriptionBox());
    }

    public void createStss(Track track, d0a d0aVar) {
        long[] syncSamples = track.getSyncSamples();
        if (syncSamples != null && syncSamples.length > 0) {
            ?? z1Var = new z1("stss");
            iq1.s(ya4.c(gob.h, z1Var, z1Var, syncSamples));
            z1Var.e = syncSamples;
            d0aVar.a(z1Var);
        }
    }

    public void createStsz(Track track, d0a d0aVar) {
        ?? z1Var = new z1("stsz");
        z1Var.f = new long[0];
        long[] jArr = this.track2SampleSizes.get(track);
        iq1.s(ya4.c(b0a.s, z1Var, z1Var, jArr));
        z1Var.f = jArr;
        d0aVar.a(z1Var);
    }

    public void createStts(Track track, d0a d0aVar) {
        long[] sampleDurations;
        ArrayList arrayList = new ArrayList();
        nzb nzbVar = null;
        for (long j : track.getSampleDurations()) {
            if (nzbVar != null && nzbVar.b == j) {
                nzbVar.a++;
            } else {
                nzbVar = new nzb(1L, j);
                arrayList.add(nzbVar);
            }
        }
        ?? z1Var = new z1("stts");
        z1Var.e = Collections.EMPTY_LIST;
        iq1.s(ya4.c(ozb.f, z1Var, z1Var, arrayList));
        z1Var.e = arrayList;
        d0aVar.a(z1Var);
    }

    public i9c createTrackBox(Track track, Mp4Movie mp4Movie) {
        String str;
        ?? b2Var = new b2("trak");
        ?? z1Var = new z1("tkhd");
        eq6 eq6Var = eq6.j;
        z1Var.x = eq6Var;
        z6d c = ya4.c(n9c.a0, z1Var, z1Var, new Boolean(true));
        bj9.a().getClass();
        bj9.b(c);
        z1Var.g(z1Var.d() | 1);
        z6d c2 = ya4.c(n9c.b0, z1Var, z1Var, new Boolean(true));
        bj9.a().getClass();
        bj9.b(c2);
        z1Var.g(z1Var.d() | 2);
        z6d c3 = ya4.c(n9c.c0, z1Var, z1Var, new Boolean(true));
        bj9.a().getClass();
        bj9.b(c3);
        z1Var.g(z1Var.d() | 4);
        if (track.isAudio()) {
            iq1.s(ya4.c(n9c.X, z1Var, z1Var, eq6Var));
            z1Var.x = eq6Var;
        } else {
            eq6 matrix = mp4Movie.getMatrix();
            iq1.s(ya4.c(n9c.X, z1Var, z1Var, matrix));
            z1Var.x = matrix;
        }
        iq1.s(ya4.c(n9c.V, z1Var, z1Var, new Integer(0)));
        z1Var.s = 0;
        Date creationTime = track.getCreationTime();
        iq1.s(ya4.c(n9c.Q, z1Var, z1Var, creationTime));
        z1Var.e = creationTime;
        if (kqe.a(creationTime) >= 4294967296L) {
            z1Var.h();
        }
        long timescale = (getTimescale(mp4Movie) * track.getDuration()) / track.getTimeScale();
        iq1.s(ya4.c(n9c.T, z1Var, z1Var, new Long(timescale)));
        z1Var.n = timescale;
        if (timescale >= 4294967296L) {
            z1Var.g(1);
        }
        double height = track.getHeight();
        iq1.s(ya4.c(n9c.Z, z1Var, z1Var, new Double(height)));
        z1Var.E = height;
        double width = track.getWidth();
        iq1.s(ya4.c(n9c.Y, z1Var, z1Var, new Double(width)));
        z1Var.y = width;
        iq1.s(ya4.c(n9c.U, z1Var, z1Var, new Integer(0)));
        z1Var.r = 0;
        Date date = new Date();
        iq1.s(ya4.c(n9c.R, z1Var, z1Var, date));
        z1Var.f = date;
        if (kqe.a(date) >= 4294967296L) {
            z1Var.h();
        }
        long trackId = track.getTrackId() + 1;
        iq1.s(ya4.c(n9c.S, z1Var, z1Var, new Long(trackId)));
        z1Var.h = trackId;
        float volume = track.getVolume();
        iq1.s(ya4.c(n9c.W, z1Var, z1Var, new Float(volume)));
        z1Var.w = volume;
        b2Var.a(z1Var);
        z83 z83Var = new z83("mdia", (byte) 2);
        b2Var.a(z83Var);
        ?? z1Var2 = new z1("mdhd");
        z1Var2.e = new Date();
        z1Var2.f = new Date();
        z1Var2.r = "eng";
        Date creationTime2 = track.getCreationTime();
        iq1.s(ya4.c(ex6.F, z1Var2, z1Var2, creationTime2));
        z1Var2.e = creationTime2;
        long duration = track.getDuration();
        iq1.s(ya4.c(ex6.H, z1Var2, z1Var2, new Long(duration)));
        z1Var2.n = duration;
        long timeScale = track.getTimeScale();
        iq1.s(ya4.c(ex6.G, z1Var2, z1Var2, new Long(timeScale)));
        z1Var2.h = timeScale;
        iq1.s(ya4.c(ex6.I, z1Var2, z1Var2, "eng"));
        z1Var2.r = "eng";
        z83Var.a(z1Var2);
        ?? z1Var3 = new z1("hdlr");
        z1Var3.f = null;
        z1Var3.s = true;
        if (track.isAudio()) {
            str = "SoundHandle";
        } else {
            str = "VideoHandle";
        }
        iq1.s(ya4.c(si5.y, z1Var3, z1Var3, str));
        z1Var3.f = str;
        String handler = track.getHandler();
        iq1.s(ya4.c(si5.E, z1Var3, z1Var3, handler));
        z1Var3.e = handler;
        z83Var.a(z1Var3);
        z83 z83Var2 = new z83("minf", (byte) 3);
        z83Var2.a(track.getMediaHeaderBox());
        z83 z83Var3 = new z83("dinf", (byte) 0);
        z83 z83Var4 = new z83("dref", (byte) 1);
        z83Var3.a(z83Var4);
        ?? z1Var4 = new z1("url ");
        z1Var4.g(1);
        z83Var4.a(z1Var4);
        z83Var2.a(z83Var3);
        z83Var2.a(createStbl(track));
        z83Var.a(z83Var2);
        return b2Var;
    }

    public void finishMovie(File file) {
        if (file == null) {
            finishMovie();
            return;
        }
        this.fos.flush();
        long position = this.fc.position();
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
        ul.E(this.currentMp4Movie.getCacheFile(), file);
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        try {
            FileChannel channel = randomAccessFile.getChannel();
            channel.position(position);
            if (this.mdat.getContentSize() != 0) {
                channel.position(this.mdat.getOffset());
                this.mdat.getBox(channel);
                channel.position(position);
            }
            this.track2SampleSizes.clear();
            ArrayList<Track> tracks = this.currentMp4Movie.getTracks();
            int size = tracks.size();
            int i = 0;
            while (i < size) {
                Track track = tracks.get(i);
                i++;
                Track track2 = track;
                ArrayList<Sample> samples = track2.getSamples();
                int size2 = samples.size();
                long[] jArr = new long[size2];
                for (int i2 = 0; i2 < size2; i2++) {
                    jArr[i2] = samples.get(i2).getSize();
                }
                this.track2SampleSizes.put(track2, jArr);
            }
            createMovieBox(this.currentMp4Movie).getBox(channel);
            channel.close();
            randomAccessFile.close();
        } catch (Throwable th) {
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public long getLastFrameTimestamp(int i) {
        return this.currentMp4Movie.getLastFrameTimestamp(i);
    }

    public long getTimescale(Mp4Movie mp4Movie) {
        long j;
        if (!mp4Movie.getTracks().isEmpty()) {
            j = mp4Movie.getTracks().iterator().next().getTimeScale();
        } else {
            j = 0;
        }
        ArrayList<Track> tracks = mp4Movie.getTracks();
        int size = tracks.size();
        int i = 0;
        while (i < size) {
            Track track = tracks.get(i);
            i++;
            j = gcd(track.getTimeScale(), j);
        }
        return j;
    }

    public void setAllowSyncFiles(boolean z) {
        this.allowSyncFiles = z;
    }

    public long writeSampleData(int i, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, boolean z) {
        boolean z2;
        if (this.writeNewMdat) {
            this.mdat.setContentSize(0L);
            this.mdat.getBox(this.fc);
            this.mdat.setDataOffset(this.dataOffset);
            this.dataOffset += 16;
            this.wroteSinceLastMdat += 16;
            this.writeNewMdat = false;
        }
        InterleaveChunkMdat interleaveChunkMdat = this.mdat;
        interleaveChunkMdat.setContentSize(interleaveChunkMdat.getContentSize() + bufferInfo.size);
        long j = this.wroteSinceLastMdat + bufferInfo.size;
        this.wroteSinceLastMdat = j;
        if (j >= 32768) {
            z2 = true;
            if (this.splitMdat) {
                flushCurrentMdat();
                this.writeNewMdat = true;
            }
            this.wroteSinceLastMdat = 0L;
        } else {
            z2 = false;
        }
        this.currentMp4Movie.addSample(i, this.dataOffset, bufferInfo);
        if (z) {
            this.sizeBuffer.position(0);
            this.sizeBuffer.putInt(bufferInfo.size - 4);
            this.sizeBuffer.position(0);
            this.fc.write(this.sizeBuffer);
            byteBuffer.position(bufferInfo.offset + 4);
        } else {
            byteBuffer.position(bufferInfo.offset);
        }
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        this.fc.write(byteBuffer);
        this.dataOffset += bufferInfo.size;
        if (!z2) {
            return 0L;
        }
        this.fos.flush();
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
        return this.fc.position();
    }

    public static class InterleaveChunkMdat implements uz0 {
        private long contentSize;
        private long dataOffset;
        private sx2 parent;

        private InterleaveChunkMdat() {
            this.contentSize = 1073741824L;
            this.dataOffset = 0L;
        }

        private boolean isSmallBox(long j) {
            if (j + 8 < 4294967296L) {
                return true;
            }
            return false;
        }

        @Override
        public void getBox(WritableByteChannel writableByteChannel) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            long size = getSize();
            if (isSmallBox(size)) {
                allocate.putInt((int) size);
            } else {
                allocate.putInt(1);
            }
            allocate.put(ay5.d("mdat"));
            if (isSmallBox(size)) {
                allocate.put(new byte[8]);
            } else {
                allocate.putLong(size);
            }
            allocate.rewind();
            writableByteChannel.write(allocate);
        }

        public long getContentSize() {
            return this.contentSize;
        }

        public long getOffset() {
            return this.dataOffset;
        }

        @Override
        public sx2 getParent() {
            return this.parent;
        }

        @Override
        public long getSize() {
            return this.contentSize + 16;
        }

        @Override
        public String getType() {
            return "mdat";
        }

        public void setContentSize(long j) {
            this.contentSize = j;
        }

        public void setDataOffset(long j) {
            this.dataOffset = j;
        }

        @Override
        public void setParent(sx2 sx2Var) {
            this.parent = sx2Var;
        }

        public InterleaveChunkMdat(int i) {
            this();
        }

        public void parse(k93 k93Var, ByteBuffer byteBuffer, long j, c01 c01Var) {
        }
    }

    public void createSidx(Track track, d0a d0aVar) {
    }

    public void finishMovie() {
        if (this.mdat.getContentSize() != 0) {
            flushCurrentMdat();
        }
        ArrayList<Track> tracks = this.currentMp4Movie.getTracks();
        int size = tracks.size();
        int i = 0;
        while (i < size) {
            Track track = tracks.get(i);
            i++;
            Track track2 = track;
            ArrayList<Sample> samples = track2.getSamples();
            int size2 = samples.size();
            long[] jArr = new long[size2];
            for (int i2 = 0; i2 < size2; i2++) {
                jArr[i2] = samples.get(i2).getSize();
            }
            this.track2SampleSizes.put(track2, jArr);
        }
        createMovieBox(this.currentMp4Movie).getBox(this.fc);
        this.fos.flush();
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
        this.fc.close();
        this.fos.close();
    }
}
