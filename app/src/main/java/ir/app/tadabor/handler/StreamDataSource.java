package ir.app.tadabor.handler;

import android.net.Uri;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.upstream.BaseDataSource;
import com.google.android.exoplayer2.upstream.DataSpec;

import java.io.IOException;
import java.io.InputStream;
import java.io.PipedInputStream;

public class StreamDataSource extends BaseDataSource {
    private final InputStream inputStream;

    public StreamDataSource(PipedInputStream inputStream) {
        super(false);
        this.inputStream = inputStream;
    }

    @Override
    public long open(DataSpec dataSpec) {
        return C.LENGTH_UNSET;
    }

    @Override
    public int read(byte[] buffer, int offset, int readLength) throws IOException {
        return inputStream.read(buffer, offset, readLength);
    }

    @Override
    public Uri getUri() {
        return null;
    }

    @Override
    public void close() {
        // DO NOT close the stream to avoid "Pipe closed" error
    }
}
