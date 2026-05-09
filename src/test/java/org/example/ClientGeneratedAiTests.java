package org. example; 

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.mock;
import org.mockito.Mock;
import org. junit. jupiter. api. BeforeEach; 
import org. junit. jupiter. api. Test; 
import org. junit. jupiter. api. extension. ExtendWith; 
import org. mockito. InjectMocks; 
import org. mockito. Mock; 
import org. mockito. junit. jupiter. MockitoExtension; 
import static org. assertj. core. api. Assertions. assertThat; 
import static org. assertj. core. api. Assertions. assertThatThrownBy; 
import static org. mockito. Mockito. *; 
@ExtendWith (MockitoExtension. class) 
public class ClientGeneratedAiTests { 
    @Mock 
    private Service service; 
    @InjectMocks 
    private Client client; 
    @BeforeEach 
    void setUp() { 
        // Reset mocks before each test 
        reset (service); 
    } 
    @Test 
    void greeting_ givenValidNameWithEvenLength_ shouldReturnUppercaseGreeting() { 
        // GIVEN 
        String name = "Alice"; 
        when (service. isEven (name. length ())). thenReturn (true); 
        // WHEN 
        String result = client. greeting (name); 
        // THEN 
        assertThat (result). isEqualTo ("HELLO, ALICE"); 
        verify (service). isEven (name. length ()); 
    } 
    @Test 
    void greeting_ givenValidNameWithOddLength_ shouldReturnLowercaseGreeting() { 
        // GIVEN 
        String name = "Bob"; 
        when (service. isEven (name. length ())). thenReturn (false); 
        // WHEN 
        String result = client. greeting (name); 
        // THEN 
        assertThat (result). isEqualTo ("Hello, Bob"); 
        verify (service). isEven (name. length ()); 
    } 
    @Test 
    void greeting_ givenNullName_ shouldThrowIllegalArgumentException() { 
        // GIVEN 
        String name = null; 
        // WHEN & THEN 
        assertThatThrownBy (() -> client. greeting (name)) 
                . isInstanceOf (IllegalArgumentException. class) 
                . hasMessage ("'name' must not be null or empty"); 
    } 
    @Test 
    void greeting_ givenEmptyName_ shouldThrowIllegalArgumentException() { 
        // GIVEN 
        String name = ""; 
        // WHEN & THEN 
        assertThatThrownBy (() -> client. greeting (name)) 
                . isInstanceOf (IllegalArgumentException. class) 
                . hasMessage ("'name' must not be null or empty"); 
    } 
    @Test 
    void greeting_ givenBlankName_ shouldThrowIllegalArgumentException() { 
        // GIVEN 
        String name = "   "; 
        // WHEN & THEN 
        assertThatThrownBy (() -> client. greeting (name)) 
                . isInstanceOf (IllegalArgumentException. class) 
                . hasMessage ("'name' must not be null or empty"); 
    } 
}
