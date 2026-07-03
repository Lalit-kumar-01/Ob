package first.example.HEHE.exception;


import lombok.Data;

import java.util.List;

@Data
public class PatchException extends RuntimeException{
    private List<String> err;
    public PatchException(List<String> err){
        this.err=err;
    }
}
