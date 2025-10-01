package chess;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;

/**
 * Represents a single chess piece
 * <p>
 * Note: You can add to this class, but you may not alter
 * signature of the existing methods.
 */
public class ChessPiece {

    private final ChessGame.TeamColor pieceColor;
    private final ChessPiece.PieceType type;

    public ChessPiece(ChessGame.TeamColor pieceColor, ChessPiece.PieceType type) {
        this.pieceColor = pieceColor;
        this.type = type;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ChessPiece that = (ChessPiece) o;
        return pieceColor == that.pieceColor && type == that.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(pieceColor, type);
    }

    /**
     * The various different chess piece options
     */
    public enum PieceType {
        KING,
        QUEEN,
        BISHOP,
        KNIGHT,
        ROOK,
        PAWN
    }

    /**
     * @return Which team this chess piece belongs to
     */
    public ChessGame.TeamColor getTeamColor() {
        return pieceColor;
    }

    /**
     * @return which type of chess piece this piece is
     */
    public PieceType getPieceType() {
        return type;
    }

    /**
     * Calculates all the positions a chess piece can move to
     * Does not take into account moves that are illegal due to leaving the king in
     * danger
     *
     * @return Collection of valid moves
     */
    public Collection<ChessMove> pieceMoves(ChessBoard board, ChessPosition myPosition) {
        Collection<ChessMove> validMoves = new ArrayList<>();

        int startRow = myPosition.getRow();
        int startCol = myPosition.getColumn();

        switch (this.getPieceType()){
            case BISHOP:
                int[][] bishopdirections = {{1,1},{1,-1},{-1,-1},{-1,1}};

                for(int[] directions : bishopdirections){
                    int newRow = startRow + directions[0];
                    int newCol = startCol + directions[1];

                    while(newRow <= 8 && newRow >= 1 && newCol <= 8 && newCol >= 1){
                        ChessPosition newPosition = new ChessPosition(newRow, newCol);
                        ChessPiece pieceAtNewPosition = board.getPiece(newPosition);

                        if(pieceAtNewPosition == null){
                            validMoves.add(new ChessMove(myPosition,newPosition, null));
                        } else {
                            if(pieceAtNewPosition.getTeamColor() != this.getTeamColor()){
                                validMoves.add(new ChessMove(myPosition,newPosition, null));
                            }

                            break;
                        }

                        newRow += directions[0];
                        newCol += directions[1];
                    }
                }

                break;

            case ROOK:
                int[][] rookdirections = {{1,0},{0,1},{0,-1},{-1,0}};

                for(int[] directions : rookdirections){
                    int newRow = startRow + directions[0];
                    int newCol = startCol + directions[1];

                    while(newRow <= 8 && newRow >= 1 && newCol <= 8 && newCol >= 1){
                        ChessPosition newPosition = new ChessPosition(newRow, newCol);
                        ChessPiece pieceAtNewPosition = board.getPiece(newPosition);

                        if(pieceAtNewPosition == null){
                            validMoves.add(new ChessMove(myPosition,newPosition, null));
                        } else {
                            if(pieceAtNewPosition.getTeamColor() != this.getTeamColor()){
                                validMoves.add(new ChessMove(myPosition,newPosition, null));
                            }

                            break;
                        }

                        newRow += directions[0];
                        newCol += directions[1];
                    }
                }

                break;

            case QUEEN:
                int[][] queendirections = {{1,1},{1,-1},{-1,-1},{-1,1},{1,0},{0,1},{0,-1},{-1,0}};

                for(int[] directions : queendirections){
                    int newRow = startRow + directions[0];
                    int newCol = startCol + directions[1];

                    while(newRow <= 8 && newRow >= 1 && newCol <= 8 && newCol >= 1){
                        ChessPosition newPosition = new ChessPosition(newRow, newCol);
                        ChessPiece pieceAtNewPosition = board.getPiece(newPosition);

                        if(pieceAtNewPosition == null){
                            validMoves.add(new ChessMove(myPosition,newPosition, null));
                        } else {
                            if(pieceAtNewPosition.getTeamColor() != this.getTeamColor()){
                                validMoves.add(new ChessMove(myPosition,newPosition, null));
                            }

                            break;
                        }

                        newRow += directions[0];
                        newCol += directions[1];
                    }
                }

                break;

            case KING:
                int[][] kingdirections = {{1,1},{1,-1},{-1,-1},{-1,1},{1,0},{0,1},{0,-1},{-1,0}};

                for(int[] directions : kingdirections) {
                    int newRow = startRow + directions[0];
                    int newCol = startCol + directions[1];

                    if (newRow <= 8 && newRow >= 1 && newCol <= 8 && newCol >= 1) {
                        ChessPosition newPosition = new ChessPosition(newRow, newCol);
                        ChessPiece pieceAtNewPosition = board.getPiece(newPosition);

                        if (pieceAtNewPosition == null || pieceAtNewPosition.getTeamColor() != this.getTeamColor()) {
                            validMoves.add(new ChessMove(myPosition, newPosition, null));
                        }
                    }
                }

                break;

            case KNIGHT:
                int[][] knightirections = {{2,-1},{2,1},{-2,-1},{-2,1},{1,-2},{1,2},{-1,2},{-1,-2}};

                for(int[] directions : knightirections) {
                    int newRow = startRow + directions[0];
                    int newCol = startCol + directions[1];

                    if (newRow <= 8 && newRow >= 1 && newCol <= 8 && newCol >= 1) {
                        ChessPosition newPosition = new ChessPosition(newRow, newCol);
                        ChessPiece pieceAtNewPosition = board.getPiece(newPosition);

                        if (pieceAtNewPosition == null || pieceAtNewPosition.getTeamColor() != this.getTeamColor()) {
                            validMoves.add(new ChessMove(myPosition, newPosition, null));
                        }
                    }
                }

                break;

            case PAWN:
                int pawndirections;
                int promotionrow;

                if(this.getTeamColor() == ChessGame.TeamColor.WHITE){
                    pawndirections = 1;
                    startRow = 2;
                    promotionrow = 8;
                    } else {
                        pawndirections = -1;
                        startRow = 7;
                        promotionrow = 1;
                    }

                int newRow = myPosition.getRow() + pawndirections;
                int newCol = myPosition.getColumn();

                if(newRow <= 8 && newRow >= 1){
                    ChessPosition newPosition = new ChessPosition(newRow, newCol);
                    ChessPiece pieceAtNewPosition = board.getPiece(newPosition);

                    if(pieceAtNewPosition == null){
                        if(newRow == promotionrow){
                            validMoves.add(new ChessMove(myPosition, newPosition, PieceType.QUEEN));
                            validMoves.add(new ChessMove(myPosition, newPosition, PieceType.ROOK));
                            validMoves.add(new ChessMove(myPosition, newPosition, PieceType.KNIGHT));
                            validMoves.add(new ChessMove(myPosition, newPosition, PieceType.BISHOP));
                        } else {
                            validMoves.add(new ChessMove(myPosition, newPosition, null));
                        }
                    }
                }

                //second move

                if(myPosition.getRow() == startRow){

                    int twoRow = myPosition.getRow() + (pawndirections * 2);
                    int twoCol = myPosition.getColumn();

                    ChessPosition first = new ChessPosition(newRow, newCol);
                    ChessPosition second = new ChessPosition(twoRow, twoCol);

                    if(board.getPiece(first) == null && board.getPiece(second) == null){
                        validMoves.add(new ChessMove(myPosition, second, null));
                    }
                }

                // diagonal

                int[][] diagonalpawn = {{pawndirections, 1},{pawndirections, -1}};

                for(int[] directions : diagonalpawn){
                    int diagRow = myPosition.getRow() + directions[0];
                    int diagCol = myPosition.getColumn() + directions[1];

                    if(diagRow <= 8 && diagRow >= 1 && diagCol <= 8 && diagCol >= 1){
                        ChessPosition newPosition = new ChessPosition(diagRow, diagCol);
                        ChessPiece pieceAtNewPosition = board.getPiece(newPosition);

                        if(pieceAtNewPosition != null && pieceAtNewPosition.getTeamColor() != this.getTeamColor()){
                            if(diagRow == promotionrow){
                                validMoves.add(new ChessMove(myPosition, newPosition, PieceType.QUEEN));
                                validMoves.add(new ChessMove(myPosition, newPosition, PieceType.ROOK));
                                validMoves.add(new ChessMove(myPosition, newPosition, PieceType.KNIGHT));
                                validMoves.add(new ChessMove(myPosition, newPosition, PieceType.BISHOP));
                            }else{
                                validMoves.add(new ChessMove(myPosition, newPosition, null));
                            }

                        }
                    }
                }



        }
        return validMoves;
    }
}
